CREATE TRIGGER TR_BLOCK_EXTREME_	
   ON  OCENA
   AFTER INSERT,UPDATE
AS 
BEGIN

DECLARE @IDZanr int
DECLARE @IDKor int


Declare @MyCursor Cursor
SET @MyCursor = CURSOR FOR
Select p.IDZanr, i.IDKor FROM PRIPADANJE p JOIN inserted i  ON  p.IDFilm = i.IDFilm
OPEN @MyCursor
FETCH NEXT FROM @MyCursor INTO @IDZanr, @IDKor

WHILE @@FETCH_STATUS = 0
BEGIN

	DECLARE @brEkstremnih int
	DECLARE @brNeutralnih int

	SET @brEkstremnih = (SELECT COUNT(*) 
						 FROM OCENA o join PRIPADANJE p ON o.IDFilm = p.IDFilm
						 WHERE (o.ocena = 1 or o.ocena = 10) and o.IDKor = @IDKor and p.IDZanr = @IDZanr)

	SET @brNeutralnih = (SELECT COUNT(*) 
						 FROM OCENA o join PRIPADANJE p ON o.IDFilm = p.IDFilm
						 WHERE (o.ocena = 6 or o.ocena = 7 or o.ocena = 8) and o.IDKor = @IDKor and p.IDZanr = @IDZanr)

	IF(@brNeutralnih < 3 and @brEkstremnih > 4)
		THROW 50001, N'Ekstremna ocena je blokirana pravilom po žanru.', 1;


	FETCH NEXT FROM @MyCursor INTO @IDZanr, @IDKor
END

CLOSE @MyCursor
DEALLOCATE @MyCursor

END