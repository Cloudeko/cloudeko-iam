CREATE TABLE "iam_key" ("uid" TEXT NOT NULL DEFAULT (lower(hex(randomblob(4)) || '-' || hex(randomblob(2)) || '-4' || substr(hex(randomblob(2)), 2) || '-' || substr('89ab', 1 + (abs(random()) % 4), 1) || substr(hex(randomblob(2)), 2) || '-' || hex(randomblob(6)))), "name" TEXT NOT NULL, "parent" TEXT, "display_name" TEXT, "labels" TEXT NOT NULL DEFAULT '{}', "revision" INTEGER NOT NULL DEFAULT 1, "create_time" TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z'), "update_time" TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z'), "delete_time" TEXT, "purge_time" TEXT, "purpose" TEXT NOT NULL, "algorithm" TEXT NOT NULL, "rotation_period" INTEGER NOT NULL, "next_rotation_time" TEXT, "primary_version" TEXT NOT NULL, "resource" TEXT NOT NULL, CONSTRAINT "pk_iam_key" PRIMARY KEY ("uid"), CONSTRAINT "ck_iam_key_purpose" CHECK (("purpose" IN ('PURPOSE_UNSPECIFIED', 'ENCRYPTION', 'MAC', 'SIGNING'))), CONSTRAINT "ck_iam_key_algorithm" CHECK (("algorithm" IN ('ALGORITHM_UNSPECIFIED', 'AES256_GCM', 'HMAC_SHA256', 'RS256', 'ES256', 'EDDSA'))), CONSTRAINT "fk_iam_key_resource" FOREIGN KEY ("resource") REFERENCES "iam_node" ("name") ON DELETE CASCADE);

CREATE UNIQUE INDEX "ux_iam_key_resource" ON "iam_key" ("resource");

CREATE UNIQUE INDEX "ux_iam_key_name" ON "iam_key" ("name");

CREATE INDEX "ix_iam_key_parent" ON "iam_key" ("parent");

CREATE TABLE "iam_key_version" ("uid" TEXT NOT NULL DEFAULT (lower(hex(randomblob(4)) || '-' || hex(randomblob(2)) || '-4' || substr(hex(randomblob(2)), 2) || '-' || substr('89ab', 1 + (abs(random()) % 4), 1) || substr(hex(randomblob(2)), 2) || '-' || hex(randomblob(6)))), "name" TEXT NOT NULL, "parent" TEXT, "display_name" TEXT, "labels" TEXT NOT NULL DEFAULT '{}', "revision" INTEGER NOT NULL DEFAULT 1, "create_time" TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z'), "update_time" TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z'), "delete_time" TEXT, "purge_time" TEXT, "number" INTEGER NOT NULL, "state" TEXT NOT NULL, "algorithm" TEXT NOT NULL, "public_key" TEXT, "sealed" BLOB NOT NULL, "public_key_info" BLOB, CONSTRAINT "pk_iam_key_version" PRIMARY KEY ("uid"), CONSTRAINT "ck_iam_key_version_state" CHECK (("state" IN ('STATE_UNSPECIFIED', 'ENABLED', 'DISABLED'))), CONSTRAINT "ck_iam_key_version_algorithm" CHECK (("algorithm" IN ('ALGORITHM_UNSPECIFIED', 'AES256_GCM', 'HMAC_SHA256', 'RS256', 'ES256', 'EDDSA'))), CONSTRAINT "fk_iam_key_version_parent" FOREIGN KEY ("parent") REFERENCES "iam_key" ("name") ON DELETE CASCADE);

CREATE UNIQUE INDEX "ux_iam_key_version_name" ON "iam_key_version" ("name");

CREATE UNIQUE INDEX "ux_iam_key_version_parent_number" ON "iam_key_version" ("parent", "number");

CREATE TABLE "iam_account" ("uid" TEXT NOT NULL DEFAULT (lower(hex(randomblob(4)) || '-' || hex(randomblob(2)) || '-4' || substr(hex(randomblob(2)), 2) || '-' || substr('89ab', 1 + (abs(random()) % 4), 1) || substr(hex(randomblob(2)), 2) || '-' || hex(randomblob(6)))), "name" TEXT NOT NULL, "parent" TEXT, "display_name" TEXT, "labels" TEXT NOT NULL DEFAULT '{}', "revision" INTEGER NOT NULL DEFAULT 1, "create_time" TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z'), "update_time" TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z'), "delete_time" TEXT, "purge_time" TEXT, "kind" TEXT NOT NULL, "resource" TEXT NOT NULL, CONSTRAINT "pk_iam_account" PRIMARY KEY ("uid"), CONSTRAINT "ck_iam_account_kind" CHECK (("kind" IN ('KIND_UNSPECIFIED', 'HUMAN', 'SERVICE'))), CONSTRAINT "fk_iam_account_resource" FOREIGN KEY ("resource") REFERENCES "iam_node" ("name") ON DELETE CASCADE);

CREATE UNIQUE INDEX "ux_iam_account_resource" ON "iam_account" ("resource");

CREATE UNIQUE INDEX "ux_iam_account_name" ON "iam_account" ("name");

CREATE TABLE "iam_identifier" ("uid" TEXT NOT NULL DEFAULT (lower(hex(randomblob(4)) || '-' || hex(randomblob(2)) || '-4' || substr(hex(randomblob(2)), 2) || '-' || substr('89ab', 1 + (abs(random()) % 4), 1) || substr(hex(randomblob(2)), 2) || '-' || hex(randomblob(6)))), "name" TEXT NOT NULL, "parent" TEXT, "display_name" TEXT, "labels" TEXT NOT NULL DEFAULT '{}', "revision" INTEGER NOT NULL DEFAULT 1, "create_time" TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z'), "update_time" TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z'), "delete_time" TEXT, "purge_time" TEXT, "kind" TEXT NOT NULL, "value" TEXT NOT NULL, "verified" INTEGER NOT NULL, "primary" INTEGER NOT NULL, "claim" TEXT NOT NULL, CONSTRAINT "pk_iam_identifier" PRIMARY KEY ("uid"), CONSTRAINT "fk_iam_identifier_parent" FOREIGN KEY ("parent") REFERENCES "iam_account" ("name") ON DELETE CASCADE);

CREATE UNIQUE INDEX "ux_iam_identifier_name" ON "iam_identifier" ("name");

CREATE INDEX "ix_iam_identifier_parent" ON "iam_identifier" ("parent");

CREATE INDEX "ix_iam_identifier_kind_value" ON "iam_identifier" ("kind", "value");

CREATE UNIQUE INDEX "ux_iam_identifier_claim" ON "iam_identifier" ("claim");

CREATE TABLE "iam_factor" ("uid" TEXT NOT NULL DEFAULT (lower(hex(randomblob(4)) || '-' || hex(randomblob(2)) || '-4' || substr(hex(randomblob(2)), 2) || '-' || substr('89ab', 1 + (abs(random()) % 4), 1) || substr(hex(randomblob(2)), 2) || '-' || hex(randomblob(6)))), "name" TEXT NOT NULL, "parent" TEXT, "display_name" TEXT, "labels" TEXT NOT NULL DEFAULT '{}', "revision" INTEGER NOT NULL DEFAULT 1, "create_time" TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z'), "update_time" TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z'), "delete_time" TEXT, "purge_time" TEXT, "kind" TEXT NOT NULL, "state" TEXT NOT NULL, "secret" BLOB NOT NULL, "credential_id" TEXT NOT NULL, "counter" INTEGER NOT NULL, "user_verified" INTEGER NOT NULL, CONSTRAINT "pk_iam_factor" PRIMARY KEY ("uid"), CONSTRAINT "ck_iam_factor_kind" CHECK (("kind" IN ('KIND_UNSPECIFIED', 'PASSWORD', 'TOTP', 'PASSKEY', 'RECOVERY_CODES', 'PROVIDER'))), CONSTRAINT "ck_iam_factor_state" CHECK (("state" IN ('STATE_UNSPECIFIED', 'PENDING', 'ACTIVE'))), CONSTRAINT "fk_iam_factor_parent" FOREIGN KEY ("parent") REFERENCES "iam_account" ("name") ON DELETE CASCADE);

CREATE UNIQUE INDEX "ux_iam_factor_name" ON "iam_factor" ("name");

CREATE INDEX "ix_iam_factor_parent" ON "iam_factor" ("parent");

CREATE INDEX "ix_iam_factor_credential_id" ON "iam_factor" ("credential_id");

CREATE TABLE "iam_session" ("uid" TEXT NOT NULL DEFAULT (lower(hex(randomblob(4)) || '-' || hex(randomblob(2)) || '-4' || substr(hex(randomblob(2)), 2) || '-' || substr('89ab', 1 + (abs(random()) % 4), 1) || substr(hex(randomblob(2)), 2) || '-' || hex(randomblob(6)))), "name" TEXT NOT NULL, "parent" TEXT, "display_name" TEXT, "labels" TEXT NOT NULL DEFAULT '{}', "revision" INTEGER NOT NULL DEFAULT 1, "create_time" TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z'), "update_time" TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z'), "delete_time" TEXT, "purge_time" TEXT, "expire_time" TEXT NOT NULL, "idle_expire_time" TEXT NOT NULL, CONSTRAINT "pk_iam_session" PRIMARY KEY ("uid"), CONSTRAINT "fk_iam_session_parent" FOREIGN KEY ("parent") REFERENCES "iam_account" ("name") ON DELETE CASCADE);

CREATE UNIQUE INDEX "ux_iam_session_name" ON "iam_session" ("name");

CREATE INDEX "ix_iam_session_parent" ON "iam_session" ("parent");

CREATE TABLE "iam_provider_link" ("factor" TEXT NOT NULL, "provider" TEXT NOT NULL, "account_id" TEXT NOT NULL, CONSTRAINT "pk_iam_provider_link" PRIMARY KEY ("factor"), CONSTRAINT "fk_iam_provider_link_factor" FOREIGN KEY ("factor") REFERENCES "iam_factor" ("name") ON DELETE CASCADE);

CREATE UNIQUE INDEX "ux_iam_provider_link_provider_account_id" ON "iam_provider_link" ("provider", "account_id");

CREATE TABLE "iam_refresh_token" ("id" TEXT NOT NULL, "session" TEXT NOT NULL, "mac" BLOB NOT NULL, "create_time" TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z'), "use_time" TEXT, CONSTRAINT "pk_iam_refresh_token" PRIMARY KEY ("id"), CONSTRAINT "fk_iam_refresh_token_session" FOREIGN KEY ("session") REFERENCES "iam_session" ("name") ON DELETE CASCADE);

CREATE INDEX "ix_iam_refresh_token_session" ON "iam_refresh_token" ("session");

CREATE TABLE "iam_exchange" ("id" TEXT NOT NULL, "definition" TEXT NOT NULL, "account" TEXT, "identifier" TEXT, "revision" INTEGER NOT NULL, "stage" INTEGER NOT NULL, "proofs" TEXT NOT NULL, "answers" INTEGER NOT NULL, "expire_time" TEXT NOT NULL, "nonce" BLOB, "nonce_expire_time" TEXT, "state" TEXT NOT NULL, "factor" TEXT, "request_id" TEXT, "response" BLOB, "done" INTEGER NOT NULL, "provider_account" BLOB, CONSTRAINT "pk_iam_exchange" PRIMARY KEY ("id"), CONSTRAINT "fk_iam_exchange_account" FOREIGN KEY ("account") REFERENCES "iam_account" ("name") ON DELETE CASCADE);

CREATE TABLE "iam_declaration" ("id" TEXT NOT NULL, "declaration" BLOB NOT NULL, "store_id" TEXT NOT NULL, "model_id" TEXT NOT NULL, "create_time" TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z'), "previous_id" TEXT NOT NULL, CONSTRAINT "pk_iam_declaration" PRIMARY KEY ("id"));

CREATE INDEX "ix_iam_declaration_create_time" ON "iam_declaration" ("create_time");

CREATE UNIQUE INDEX "ux_iam_declaration_previous_id" ON "iam_declaration" ("previous_id");

CREATE TABLE "iam_node" ("name" TEXT NOT NULL, "type" TEXT NOT NULL, "parent" TEXT, "create_time" TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z'), CONSTRAINT "pk_iam_node" PRIMARY KEY ("name"), CONSTRAINT "fk_iam_node_parent" FOREIGN KEY ("parent") REFERENCES "iam_node" ("name") ON DELETE RESTRICT);

CREATE INDEX "ix_iam_node_parent" ON "iam_node" ("parent");

CREATE INDEX "ix_iam_node_type" ON "iam_node" ("type");

CREATE TRIGGER "tg_iam_key_update" AFTER UPDATE ON "iam_key" BEGIN
  UPDATE "iam_key" SET "revision" = (OLD."revision" + 1), "update_time" = (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z') WHERE "iam_key"."uid" = NEW."uid";
END;

CREATE TRIGGER "tg_iam_key_version_update" AFTER UPDATE ON "iam_key_version" BEGIN
  UPDATE "iam_key_version" SET "revision" = (OLD."revision" + 1), "update_time" = (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z') WHERE "iam_key_version"."uid" = NEW."uid";
END;

CREATE TRIGGER "tg_iam_account_update" AFTER UPDATE ON "iam_account" BEGIN
  UPDATE "iam_account" SET "revision" = (OLD."revision" + 1), "update_time" = (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z') WHERE "iam_account"."uid" = NEW."uid";
END;

CREATE TRIGGER "tg_iam_identifier_update" AFTER UPDATE ON "iam_identifier" BEGIN
  UPDATE "iam_identifier" SET "revision" = (OLD."revision" + 1), "update_time" = (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z') WHERE "iam_identifier"."uid" = NEW."uid";
END;

CREATE TRIGGER "tg_iam_factor_update" AFTER UPDATE ON "iam_factor" BEGIN
  UPDATE "iam_factor" SET "revision" = (OLD."revision" + 1), "update_time" = (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z') WHERE "iam_factor"."uid" = NEW."uid";
END;

CREATE TRIGGER "tg_iam_session_update" AFTER UPDATE ON "iam_session" BEGIN
  UPDATE "iam_session" SET "revision" = (OLD."revision" + 1), "update_time" = (strftime('%Y-%m-%dT%H:%M:%f', 'now') || '000Z') WHERE "iam_session"."uid" = NEW."uid";
END;
