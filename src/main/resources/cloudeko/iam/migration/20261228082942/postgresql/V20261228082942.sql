DROP TRIGGER "rw_iam_factor" ON "iam_factor";

DROP FUNCTION "rw_iam_factor"();

ALTER TABLE "iam_factor" ADD COLUMN "expire_time" timestamptz;

COMMENT ON COLUMN "iam_factor"."expire_time" IS 'When a password expires. An exchange takes an expired password only when it also enrols a new one. Null for a
password that does not expire, and for the other kinds.';

CREATE FUNCTION "rw_iam_factor"() RETURNS trigger LANGUAGE plpgsql AS $schema$
BEGIN
  NEW."revision" := (OLD."revision" + 1);
  NEW."update_time" := CURRENT_TIMESTAMP;
  RETURN NEW;
END;
$schema$;

CREATE TRIGGER "rw_iam_factor" BEFORE UPDATE ON "iam_factor" FOR EACH ROW EXECUTE FUNCTION "rw_iam_factor"();
