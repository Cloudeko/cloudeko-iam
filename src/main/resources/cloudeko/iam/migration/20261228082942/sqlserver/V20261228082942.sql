DROP TRIGGER [tg_iam_factor_update];

ALTER TABLE [iam_factor] ADD [expire_time] DATETIME2(6) NULL;

DECLARE @iam_schema_2 sysname = SCHEMA_NAME() EXEC sp_addextendedproperty @name = N'MS_Description', @value = N'When a password expires. An exchange takes an expired password only when it also enrols a new one. Null for a
password that does not expire, and for the other kinds.', @level0type = N'SCHEMA', @level0name = @iam_schema_2, @level1type = N'TABLE', @level1name = N'iam_factor', @level2type = N'COLUMN', @level2name = N'expire_time';
GO

CREATE TRIGGER [tg_iam_factor_update] ON [iam_factor] AFTER UPDATE AS
BEGIN
  SET NOCOUNT ON;
  IF TRIGGER_NESTLEVEL(@@PROCID) > 1 RETURN;
  UPDATE [t] SET [revision] = ([d].[revision] + 1), [update_time] = SYSUTCDATETIME() FROM [iam_factor] AS [t] JOIN inserted AS [i] ON [t].[uid] = [i].[uid] LEFT JOIN deleted AS [d] ON [t].[uid] = [d].[uid];
END;
