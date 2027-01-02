CREATE TYPE "key_purpose" AS ENUM ('PURPOSE_UNSPECIFIED', 'ENCRYPTION', 'MAC', 'SIGNING');

CREATE TYPE "key_algorithm" AS ENUM ('ALGORITHM_UNSPECIFIED', 'AES256_GCM', 'HMAC_SHA256', 'RS256', 'ES256', 'EDDSA');

CREATE TYPE "key_version_state" AS ENUM ('STATE_UNSPECIFIED', 'ENABLED', 'DISABLED');

CREATE TYPE "account_kind" AS ENUM ('KIND_UNSPECIFIED', 'HUMAN', 'SERVICE');

CREATE TYPE "factor_kind" AS ENUM ('KIND_UNSPECIFIED', 'PASSWORD', 'TOTP', 'PASSKEY', 'RECOVERY_CODES', 'PROVIDER');

CREATE TYPE "factor_state" AS ENUM ('STATE_UNSPECIFIED', 'PENDING', 'ACTIVE');

CREATE TABLE "iam_key" ("uid" uuid NOT NULL DEFAULT gen_random_uuid(), "name" varchar(255) COLLATE "C" NOT NULL, "parent" varchar(256), "display_name" varchar(255), "labels" jsonb NOT NULL DEFAULT '{}', "revision" bigint NOT NULL DEFAULT 1, "create_time" timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP, "update_time" timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP, "delete_time" timestamptz, "purge_time" timestamptz, "purpose" "key_purpose" NOT NULL, "algorithm" "key_algorithm" NOT NULL, "rotation_period" bigint NOT NULL, "next_rotation_time" timestamptz, "primary_version" varchar(255) NOT NULL, "resource" varchar(256) COLLATE "C" NOT NULL, CONSTRAINT "pk_iam_key" PRIMARY KEY ("uid"));

CREATE UNIQUE INDEX "ux_iam_key_resource" ON "iam_key" ("resource");

CREATE UNIQUE INDEX "ux_iam_key_name" ON "iam_key" ("name");

CREATE INDEX "ix_iam_key_parent" ON "iam_key" ("parent");

COMMENT ON TABLE "iam_key" IS 'A key: the resource iam.cloudeko.dev/Key, with the standard fields and its own.';

COMMENT ON COLUMN "iam_key"."parent" IS 'The name of the resource it is under, such as acme.dev/Organization:organizations/acme.';

COMMENT ON COLUMN "iam_key"."rotation_period" IS 'How often the key gets a new primary version, in seconds; 0 for never.';

COMMENT ON COLUMN "iam_key"."next_rotation_time" IS 'When the key next gets a new primary version, if it rotates.';

COMMENT ON COLUMN "iam_key"."primary_version" IS 'The name of the version that encrypts and signs.';

COMMENT ON COLUMN "iam_key"."resource" IS 'The key''s resource, which is also its object in OpenFGA, such as iam.cloudeko.dev/Key:keys/payments. Deleting the
resource''s row in iam_node deletes the key.';

CREATE TABLE "iam_key_version" ("uid" uuid NOT NULL DEFAULT gen_random_uuid(), "name" varchar(255) COLLATE "C" NOT NULL, "parent" varchar(255) COLLATE "C", "display_name" varchar(255), "labels" jsonb NOT NULL DEFAULT '{}', "revision" bigint NOT NULL DEFAULT 1, "create_time" timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP, "update_time" timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP, "delete_time" timestamptz, "purge_time" timestamptz, "number" bigint NOT NULL, "state" "key_version_state" NOT NULL, "algorithm" "key_algorithm" NOT NULL, "public_key" jsonb, "sealed" bytea NOT NULL, "public_key_info" bytea, CONSTRAINT "pk_iam_key_version" PRIMARY KEY ("uid"));

CREATE UNIQUE INDEX "ux_iam_key_version_name" ON "iam_key_version" ("name");

CREATE UNIQUE INDEX "ux_iam_key_version_parent_number" ON "iam_key_version" ("parent", "number");

COMMENT ON TABLE "iam_key_version" IS 'A version of a key: the resource iam.cloudeko.dev/KeyVersion, under its key.';

COMMENT ON COLUMN "iam_key_version"."number" IS '1 for the first version of the key, and one more for each after it.';

COMMENT ON COLUMN "iam_key_version"."public_key" IS 'The public key of a signing version, as a JWK; empty for the others.';

COMMENT ON COLUMN "iam_key_version"."sealed" IS 'The key material, encrypted by the root key.';

COMMENT ON COLUMN "iam_key_version"."public_key_info" IS 'The X.509 SubjectPublicKeyInfo of a signing version; empty for the others.';

CREATE TABLE "iam_account" ("uid" uuid NOT NULL DEFAULT gen_random_uuid(), "name" varchar(255) COLLATE "C" NOT NULL, "parent" varchar(255), "display_name" varchar(255), "labels" jsonb NOT NULL DEFAULT '{}', "revision" bigint NOT NULL DEFAULT 1, "create_time" timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP, "update_time" timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP, "delete_time" timestamptz, "purge_time" timestamptz, "kind" "account_kind" NOT NULL, "resource" varchar(256) COLLATE "C" NOT NULL, CONSTRAINT "pk_iam_account" PRIMARY KEY ("uid"));

CREATE UNIQUE INDEX "ux_iam_account_resource" ON "iam_account" ("resource");

CREATE UNIQUE INDEX "ux_iam_account_name" ON "iam_account" ("name");

COMMENT ON TABLE "iam_account" IS 'An account: the resource iam.cloudeko.dev/Account, whose subject is its resource, such as
iam.cloudeko.dev/Account:accounts/anne.';

COMMENT ON COLUMN "iam_account"."resource" IS 'The account''s resource, which is also its object in OpenFGA and its subject, such as
iam.cloudeko.dev/Account:accounts/anne. Deleting the resource''s row in iam_node deletes the account.';

CREATE TABLE "iam_identifier" ("uid" uuid NOT NULL DEFAULT gen_random_uuid(), "name" varchar(255) COLLATE "C" NOT NULL, "parent" varchar(255) COLLATE "C", "display_name" varchar(255), "labels" jsonb NOT NULL DEFAULT '{}', "revision" bigint NOT NULL DEFAULT 1, "create_time" timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP, "update_time" timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP, "delete_time" timestamptz, "purge_time" timestamptz, "kind" varchar(16) NOT NULL, "value" varchar(320) COLLATE "C" NOT NULL, "verified" boolean NOT NULL, "primary" boolean NOT NULL, "claim" varchar(340) NOT NULL, CONSTRAINT "pk_iam_identifier" PRIMARY KEY ("uid"));

CREATE UNIQUE INDEX "ux_iam_identifier_name" ON "iam_identifier" ("name");

CREATE INDEX "ix_iam_identifier_parent" ON "iam_identifier" ("parent");

CREATE INDEX "ix_iam_identifier_kind_value" ON "iam_identifier" ("kind", "value");

CREATE UNIQUE INDEX "ux_iam_identifier_claim" ON "iam_identifier" ("claim");

COMMENT ON TABLE "iam_identifier" IS 'An identifier of an account: the resource iam.cloudeko.dev/Identifier, under its account.';

COMMENT ON COLUMN "iam_identifier"."kind" IS 'EMAIL, PHONE or USERNAME.';

COMMENT ON COLUMN "iam_identifier"."value" IS 'The address, the number in E.164, or the username, as Cloudeko IAM normalized it.';

COMMENT ON COLUMN "iam_identifier"."primary" IS 'Whether the account prefers it among its identifiers; the caller sets it.';

COMMENT ON COLUMN "iam_identifier"."claim" IS 'The kind and the value, as email:anne@acme.dev, once the identifier is verified, so that no two verified
identifiers hold one value; the identifier''s own name while it is not verified, so that any account can add a value
without learning or blocking whether another holds it.';

CREATE TABLE "iam_factor" ("uid" uuid NOT NULL DEFAULT gen_random_uuid(), "name" varchar(255) COLLATE "C" NOT NULL, "parent" varchar(255) COLLATE "C", "display_name" varchar(255), "labels" jsonb NOT NULL DEFAULT '{}', "revision" bigint NOT NULL DEFAULT 1, "create_time" timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP, "update_time" timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP, "delete_time" timestamptz, "purge_time" timestamptz, "kind" "factor_kind" NOT NULL, "state" "factor_state" NOT NULL, "secret" bytea NOT NULL, "credential_id" varchar(255) NOT NULL, "counter" bigint NOT NULL, "user_verified" boolean NOT NULL, "expire_time" timestamptz, CONSTRAINT "pk_iam_factor" PRIMARY KEY ("uid"));

CREATE UNIQUE INDEX "ux_iam_factor_name" ON "iam_factor" ("name");

CREATE INDEX "ix_iam_factor_parent" ON "iam_factor" ("parent");

CREATE INDEX "ix_iam_factor_credential_id" ON "iam_factor" ("credential_id");

COMMENT ON TABLE "iam_factor" IS 'A factor of an account: the resource iam.cloudeko.dev/Factor, under its account.';

COMMENT ON COLUMN "iam_factor"."state" IS 'PENDING while it is enrolled, then ACTIVE.';

COMMENT ON COLUMN "iam_factor"."secret" IS 'The password''s Argon2id hash, the TOTP secret encrypted, the passkey''s credential, the recovery codes'' MACs, or the
provider account as its sign-in proved it.';

COMMENT ON COLUMN "iam_factor"."credential_id" IS 'A passkey''s credential id, or the provider and the id of a provider account, as google:1093...; empty for the
others.';

COMMENT ON COLUMN "iam_factor"."counter" IS 'A passkey''s signature counter, or the last TOTP step that signed in.';

COMMENT ON COLUMN "iam_factor"."user_verified" IS 'Whether a passkey verified its user when it was registered.';

COMMENT ON COLUMN "iam_factor"."expire_time" IS 'When a password expires. An exchange takes an expired password only when it also enrols a new one. Null for a
password that does not expire, and for the other kinds.';

CREATE TABLE "iam_session" ("uid" uuid NOT NULL DEFAULT gen_random_uuid(), "name" varchar(255) COLLATE "C" NOT NULL, "parent" varchar(255) COLLATE "C", "display_name" varchar(255), "labels" jsonb NOT NULL DEFAULT '{}', "revision" bigint NOT NULL DEFAULT 1, "create_time" timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP, "update_time" timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP, "delete_time" timestamptz, "purge_time" timestamptz, "expire_time" timestamptz NOT NULL, "idle_expire_time" timestamptz NOT NULL, CONSTRAINT "pk_iam_session" PRIMARY KEY ("uid"));

CREATE UNIQUE INDEX "ux_iam_session_name" ON "iam_session" ("name");

CREATE INDEX "ix_iam_session_parent" ON "iam_session" ("parent");

COMMENT ON TABLE "iam_session" IS 'A session of an account: the resource iam.cloudeko.dev/Session, under its account.';

CREATE TABLE "iam_provider_link" ("factor" varchar(255) COLLATE "C" NOT NULL, "provider" varchar(63) NOT NULL, "account_id" varchar(255) NOT NULL, CONSTRAINT "pk_iam_provider_link" PRIMARY KEY ("factor"));

CREATE UNIQUE INDEX "ux_iam_provider_link_provider_account_id" ON "iam_provider_link" ("provider", "account_id");

COMMENT ON TABLE "iam_provider_link" IS 'The account at a provider that a factor of the kind PROVIDER links. The provider and the id are unique together, so
that no account at a provider is linked to two accounts. It goes with its factor.';

COMMENT ON COLUMN "iam_provider_link"."factor" IS 'The factor.';

COMMENT ON COLUMN "iam_provider_link"."provider" IS 'The name of the provider in the options, such as google.';

COMMENT ON COLUMN "iam_provider_link"."account_id" IS 'The id of the account at the provider.';

CREATE TABLE "iam_refresh_token" ("id" varchar(36) NOT NULL, "session" varchar(255) COLLATE "C" NOT NULL, "mac" bytea NOT NULL, "create_time" timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP, "use_time" timestamptz, CONSTRAINT "pk_iam_refresh_token" PRIMARY KEY ("id"));

CREATE INDEX "ix_iam_refresh_token_session" ON "iam_refresh_token" ("session");

COMMENT ON TABLE "iam_refresh_token" IS 'A refresh token of a session. A refresh trades it for the next, so a token works once; one that comes back after its
trade ends its session. It goes with its session.';

COMMENT ON COLUMN "iam_refresh_token"."id" IS 'The id of the token, before the dot in the token.';

COMMENT ON COLUMN "iam_refresh_token"."session" IS 'The session.';

COMMENT ON COLUMN "iam_refresh_token"."mac" IS 'The MAC of the token''s secret, which the MAC key of the options signs.';

COMMENT ON COLUMN "iam_refresh_token"."use_time" IS 'When a refresh traded the token for the next; unset while it works.';

CREATE TABLE "iam_exchange" ("id" varchar(36) NOT NULL, "definition" varchar(63) NOT NULL, "account" varchar(255) COLLATE "C", "identifier" varchar(255), "revision" bigint NOT NULL, "stage" integer NOT NULL, "proofs" jsonb NOT NULL, "answers" integer NOT NULL, "expire_time" timestamptz NOT NULL, "nonce" bytea, "nonce_expire_time" timestamptz, "state" jsonb NOT NULL, "factor" varchar(255), "request_id" varchar(64), "response" bytea, "done" boolean NOT NULL, "provider_account" bytea, CONSTRAINT "pk_iam_exchange" PRIMARY KEY ("id"));

COMMENT ON TABLE "iam_exchange" IS 'An exchange in progress. It is not a resource: only the Authentication service reads and writes it.';

COMMENT ON COLUMN "iam_exchange"."account" IS 'The account; unset for an exchange that names no account that exists.';

COMMENT ON COLUMN "iam_exchange"."identifier" IS 'The identifier that the exchange started with, if any.';

COMMENT ON COLUMN "iam_exchange"."stage" IS 'The stage of the definition that the exchange is in.';

COMMENT ON COLUMN "iam_exchange"."proofs" IS 'What the answers of the stage have proven, as JSON.';

COMMENT ON COLUMN "iam_exchange"."nonce" IS 'The random nonce of the stage, which a passkey answer signs, and when it, and what the verifiers keep with it, stop
working.';

COMMENT ON COLUMN "iam_exchange"."state" IS 'What the verifiers keep for the stage, such as the MAC of the code that was sent, as JSON by the name of the
answer.';

COMMENT ON COLUMN "iam_exchange"."factor" IS 'The factor that the exchange enrolls, if any.';

COMMENT ON COLUMN "iam_exchange"."request_id" IS 'The id of the last answer''s request, and the exchange that it returned.';

COMMENT ON COLUMN "iam_exchange"."done" IS 'Whether the exchange is done; a done exchange takes no answers.';

COMMENT ON COLUMN "iam_exchange"."provider_account" IS 'The account at a provider that the exchange creates an account for, as a ProviderAccount.';

CREATE TABLE "iam_declaration" ("id" varchar(36) NOT NULL, "declaration" bytea NOT NULL, "store_id" varchar(26) NOT NULL, "model_id" varchar(26) NOT NULL, "create_time" timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP, "previous_id" varchar(36) NOT NULL, CONSTRAINT "pk_iam_declaration" PRIMARY KEY ("id"));

CREATE UNIQUE INDEX "ux_iam_declaration_previous_id" ON "iam_declaration" ("previous_id");

COMMENT ON TABLE "iam_declaration" IS 'A declaration that cloudeko.iam.schema.v1.Schema wrote, with the store of grants and the model that it wrote for it.
Each declaration is written on the one that was the latest, and no two on the same one. The latest is the one that no
other is written on, and every service reads it.';

COMMENT ON COLUMN "iam_declaration"."declaration" IS 'The cloudeko.iam.schema.v1.Declaration, serialized.';

COMMENT ON COLUMN "iam_declaration"."store_id" IS 'The OpenFGA store of the grants.';

COMMENT ON COLUMN "iam_declaration"."model_id" IS 'The authorization model that the declaration wrote to the store.';

COMMENT ON COLUMN "iam_declaration"."previous_id" IS 'The id of the declaration that was the latest when this one was written; empty for the first.';

CREATE TABLE "iam_node" ("name" varchar(256) COLLATE "C" NOT NULL, "type" varchar(254) NOT NULL, "parent" varchar(256) COLLATE "C", "create_time" timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP, CONSTRAINT "pk_iam_node" PRIMARY KEY ("name"));

CREATE INDEX "ix_iam_node_parent" ON "iam_node" ("parent");

CREATE INDEX "ix_iam_node_type" ON "iam_node" ("type");

COMMENT ON TABLE "iam_node" IS 'A resource that Cloudeko IAM knows: its type and the resource it is under. The application keeps the resource itself;
Cloudeko IAM keeps where it sits, so that grants reach it from its parents and nothing is made twice.';

COMMENT ON COLUMN "iam_node"."name" IS 'The resource''s name, which is also its object in OpenFGA, such as
acme.dev/Project:organizations/acme/projects/ledger.';

COMMENT ON COLUMN "iam_node"."type" IS 'The declared type, such as acme.dev/Project.';

COMMENT ON COLUMN "iam_node"."parent" IS 'The name of the resource it is under; unset for a resource at the top.';

ALTER TABLE "iam_key" ADD CONSTRAINT "fk_iam_key_resource" FOREIGN KEY ("resource") REFERENCES "iam_node" ("name") ON DELETE CASCADE;

ALTER TABLE "iam_key_version" ADD CONSTRAINT "fk_iam_key_version_parent" FOREIGN KEY ("parent") REFERENCES "iam_key" ("name") ON DELETE CASCADE;

ALTER TABLE "iam_account" ADD CONSTRAINT "fk_iam_account_resource" FOREIGN KEY ("resource") REFERENCES "iam_node" ("name") ON DELETE CASCADE;

ALTER TABLE "iam_identifier" ADD CONSTRAINT "fk_iam_identifier_parent" FOREIGN KEY ("parent") REFERENCES "iam_account" ("name") ON DELETE CASCADE;

ALTER TABLE "iam_factor" ADD CONSTRAINT "fk_iam_factor_parent" FOREIGN KEY ("parent") REFERENCES "iam_account" ("name") ON DELETE CASCADE;

ALTER TABLE "iam_session" ADD CONSTRAINT "fk_iam_session_parent" FOREIGN KEY ("parent") REFERENCES "iam_account" ("name") ON DELETE CASCADE;

ALTER TABLE "iam_provider_link" ADD CONSTRAINT "fk_iam_provider_link_factor" FOREIGN KEY ("factor") REFERENCES "iam_factor" ("name") ON DELETE CASCADE;

ALTER TABLE "iam_refresh_token" ADD CONSTRAINT "fk_iam_refresh_token_session" FOREIGN KEY ("session") REFERENCES "iam_session" ("name") ON DELETE CASCADE;

ALTER TABLE "iam_exchange" ADD CONSTRAINT "fk_iam_exchange_account" FOREIGN KEY ("account") REFERENCES "iam_account" ("name") ON DELETE CASCADE;

ALTER TABLE "iam_node" ADD CONSTRAINT "fk_iam_node_parent" FOREIGN KEY ("parent") REFERENCES "iam_node" ("name") ON DELETE RESTRICT;

CREATE FUNCTION "rw_iam_key"() RETURNS trigger LANGUAGE plpgsql AS $schema$
BEGIN
  NEW."revision" := (OLD."revision" + 1);
  NEW."update_time" := CURRENT_TIMESTAMP;
  RETURN NEW;
END;
$schema$;

CREATE TRIGGER "rw_iam_key" BEFORE UPDATE ON "iam_key" FOR EACH ROW EXECUTE FUNCTION "rw_iam_key"();

CREATE FUNCTION "rw_iam_key_version"() RETURNS trigger LANGUAGE plpgsql AS $schema$
BEGIN
  NEW."revision" := (OLD."revision" + 1);
  NEW."update_time" := CURRENT_TIMESTAMP;
  RETURN NEW;
END;
$schema$;

CREATE TRIGGER "rw_iam_key_version" BEFORE UPDATE ON "iam_key_version" FOR EACH ROW EXECUTE FUNCTION "rw_iam_key_version"();

CREATE FUNCTION "rw_iam_account"() RETURNS trigger LANGUAGE plpgsql AS $schema$
BEGIN
  NEW."revision" := (OLD."revision" + 1);
  NEW."update_time" := CURRENT_TIMESTAMP;
  RETURN NEW;
END;
$schema$;

CREATE TRIGGER "rw_iam_account" BEFORE UPDATE ON "iam_account" FOR EACH ROW EXECUTE FUNCTION "rw_iam_account"();

CREATE FUNCTION "rw_iam_identifier"() RETURNS trigger LANGUAGE plpgsql AS $schema$
BEGIN
  NEW."revision" := (OLD."revision" + 1);
  NEW."update_time" := CURRENT_TIMESTAMP;
  RETURN NEW;
END;
$schema$;

CREATE TRIGGER "rw_iam_identifier" BEFORE UPDATE ON "iam_identifier" FOR EACH ROW EXECUTE FUNCTION "rw_iam_identifier"();

CREATE FUNCTION "rw_iam_factor"() RETURNS trigger LANGUAGE plpgsql AS $schema$
BEGIN
  NEW."revision" := (OLD."revision" + 1);
  NEW."update_time" := CURRENT_TIMESTAMP;
  RETURN NEW;
END;
$schema$;

CREATE TRIGGER "rw_iam_factor" BEFORE UPDATE ON "iam_factor" FOR EACH ROW EXECUTE FUNCTION "rw_iam_factor"();

CREATE FUNCTION "rw_iam_session"() RETURNS trigger LANGUAGE plpgsql AS $schema$
BEGIN
  NEW."revision" := (OLD."revision" + 1);
  NEW."update_time" := CURRENT_TIMESTAMP;
  RETURN NEW;
END;
$schema$;

CREATE TRIGGER "rw_iam_session" BEFORE UPDATE ON "iam_session" FOR EACH ROW EXECUTE FUNCTION "rw_iam_session"();
