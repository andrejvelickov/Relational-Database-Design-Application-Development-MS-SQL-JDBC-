CREATE PROCEDURE SP_REWARD_USER_
    @IDKor  INT,
    @IDFilm INT
AS
BEGIN
    SET NOCOUNT ON;

    IF (SELECT COUNT(DISTINCT IDFilm) FROM OCENA WHERE IDKor=@IDKor) < 10
    BEGIN SELECT 0 AS nagrade; RETURN; END

    IF EXISTS (
        SELECT 1
        FROM PRIPADANJE p
        WHERE p.IDFilm = @IDFilm
          AND p.IDZanr IN (
                SELECT p2.IDZanr
                FROM OCENA o
                JOIN PRIPADANJE p2 ON p2.IDFilm = o.IDFilm
                WHERE o.IDKor = @IDKor
                GROUP BY p2.IDZanr
                HAVING AVG(CAST(o.ocena AS DECIMAL(10,3))) >= 8
          )
    )
    AND (SELECT AVG(CAST(o.ocena AS DECIMAL(10,3)))
         FROM OCENA o
         WHERE o.IDFilm=@IDFilm AND o.IDKor<>@IDKor) < 6
    BEGIN
        UPDATE KORISNIK SET broj_nagrada = ISNULL(broj_nagrada,0)+1 WHERE IDKor=@IDKor;
        SELECT 1 AS nagrade; RETURN;
    END

    SELECT 0 AS nagrade;
END
GO
