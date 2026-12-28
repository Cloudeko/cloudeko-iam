DROP TRIGGER "tg_iam_factor_update";

ALTER TABLE "iam_factor" ADD COLUMN "expire_time" TEXT;

CREATE TRIGGER "tg_iam_factor_update" AFTER UPDATE ON "iam_factor" BEGIN
  UPDATE "iam_factor" SET "revision" = (OLD."revision" + 1), "update_time" = (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z') WHERE "iam_factor"."uid" = NEW."uid";
END;
