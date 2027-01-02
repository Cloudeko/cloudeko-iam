CREATE TABLE `iam_key` (`uid` UUID NOT NULL DEFAULT (UUID()), `name` VARCHAR(255) COLLATE utf8mb4_bin NOT NULL, `parent` VARCHAR(256) NULL COMMENT 'The name of the resource it is under, such as acme.dev/Organization:organizations/acme.', `display_name` VARCHAR(255) NULL, `labels` JSON NOT NULL DEFAULT '{}', `revision` BIGINT NOT NULL DEFAULT 1, `create_time` DATETIME(6) NOT NULL DEFAULT (UTC_TIMESTAMP(6)), `update_time` DATETIME(6) NOT NULL DEFAULT (UTC_TIMESTAMP(6)), `delete_time` DATETIME(6) NULL, `purge_time` DATETIME(6) NULL, `purpose` ENUM('PURPOSE_UNSPECIFIED', 'ENCRYPTION', 'MAC', 'SIGNING') NOT NULL, `algorithm` ENUM('ALGORITHM_UNSPECIFIED', 'AES256_GCM', 'HMAC_SHA256', 'RS256', 'ES256', 'EDDSA') NOT NULL, `rotation_period` BIGINT NOT NULL COMMENT 'How often the key gets a new primary version, in seconds; 0 for never.', `next_rotation_time` DATETIME(6) NULL COMMENT 'When the key next gets a new primary version, if it rotates.', `primary_version` VARCHAR(255) NOT NULL COMMENT 'The name of the version that encrypts and signs.', `resource` VARCHAR(256) COLLATE utf8mb4_bin NOT NULL COMMENT 'The key''s resource, which is also its object in OpenFGA, such as iam.cloudeko.dev/Key:keys/payments. Deleting the
resource''s row in iam_node deletes the key.', CONSTRAINT `pk_iam_key` PRIMARY KEY (`uid`));

CREATE UNIQUE INDEX `ux_iam_key_resource` ON `iam_key` (`resource`);

CREATE UNIQUE INDEX `ux_iam_key_name` ON `iam_key` (`name`);

CREATE INDEX `ix_iam_key_parent` ON `iam_key` (`parent`);

ALTER TABLE `iam_key` COMMENT = 'A key: the resource iam.cloudeko.dev/Key, with the standard fields and its own.';

CREATE TABLE `iam_key_version` (`uid` UUID NOT NULL DEFAULT (UUID()), `name` VARCHAR(255) COLLATE utf8mb4_bin NOT NULL, `parent` VARCHAR(255) COLLATE utf8mb4_bin NULL, `display_name` VARCHAR(255) NULL, `labels` JSON NOT NULL DEFAULT '{}', `revision` BIGINT NOT NULL DEFAULT 1, `create_time` DATETIME(6) NOT NULL DEFAULT (UTC_TIMESTAMP(6)), `update_time` DATETIME(6) NOT NULL DEFAULT (UTC_TIMESTAMP(6)), `delete_time` DATETIME(6) NULL, `purge_time` DATETIME(6) NULL, `number` BIGINT NOT NULL COMMENT '1 for the first version of the key, and one more for each after it.', `state` ENUM('STATE_UNSPECIFIED', 'ENABLED', 'DISABLED') NOT NULL, `algorithm` ENUM('ALGORITHM_UNSPECIFIED', 'AES256_GCM', 'HMAC_SHA256', 'RS256', 'ES256', 'EDDSA') NOT NULL, `public_key` JSON NULL COMMENT 'The public key of a signing version, as a JWK; empty for the others.', `sealed` LONGBLOB NOT NULL COMMENT 'The key material, encrypted by the root key.', `public_key_info` LONGBLOB NULL COMMENT 'The X.509 SubjectPublicKeyInfo of a signing version; empty for the others.', CONSTRAINT `pk_iam_key_version` PRIMARY KEY (`uid`));

CREATE UNIQUE INDEX `ux_iam_key_version_name` ON `iam_key_version` (`name`);

CREATE UNIQUE INDEX `ux_iam_key_version_parent_number` ON `iam_key_version` (`parent`, `number`);

ALTER TABLE `iam_key_version` COMMENT = 'A version of a key: the resource iam.cloudeko.dev/KeyVersion, under its key.';

CREATE TABLE `iam_account` (`uid` UUID NOT NULL DEFAULT (UUID()), `name` VARCHAR(255) COLLATE utf8mb4_bin NOT NULL, `parent` VARCHAR(255) NULL, `display_name` VARCHAR(255) NULL, `labels` JSON NOT NULL DEFAULT '{}', `revision` BIGINT NOT NULL DEFAULT 1, `create_time` DATETIME(6) NOT NULL DEFAULT (UTC_TIMESTAMP(6)), `update_time` DATETIME(6) NOT NULL DEFAULT (UTC_TIMESTAMP(6)), `delete_time` DATETIME(6) NULL, `purge_time` DATETIME(6) NULL, `kind` ENUM('KIND_UNSPECIFIED', 'HUMAN', 'SERVICE') NOT NULL, `resource` VARCHAR(256) COLLATE utf8mb4_bin NOT NULL COMMENT 'The account''s resource, which is also its object in OpenFGA and its subject, such as
iam.cloudeko.dev/Account:accounts/anne. Deleting the resource''s row in iam_node deletes the account.', CONSTRAINT `pk_iam_account` PRIMARY KEY (`uid`));

CREATE UNIQUE INDEX `ux_iam_account_resource` ON `iam_account` (`resource`);

CREATE UNIQUE INDEX `ux_iam_account_name` ON `iam_account` (`name`);

ALTER TABLE `iam_account` COMMENT = 'An account: the resource iam.cloudeko.dev/Account, whose subject is its resource, such as
iam.cloudeko.dev/Account:accounts/anne.';

CREATE TABLE `iam_identifier` (`uid` UUID NOT NULL DEFAULT (UUID()), `name` VARCHAR(255) COLLATE utf8mb4_bin NOT NULL, `parent` VARCHAR(255) COLLATE utf8mb4_bin NULL, `display_name` VARCHAR(255) NULL, `labels` JSON NOT NULL DEFAULT '{}', `revision` BIGINT NOT NULL DEFAULT 1, `create_time` DATETIME(6) NOT NULL DEFAULT (UTC_TIMESTAMP(6)), `update_time` DATETIME(6) NOT NULL DEFAULT (UTC_TIMESTAMP(6)), `delete_time` DATETIME(6) NULL, `purge_time` DATETIME(6) NULL, `kind` VARCHAR(16) NOT NULL COMMENT 'EMAIL, PHONE or USERNAME.', `value` VARCHAR(320) COLLATE utf8mb4_bin NOT NULL COMMENT 'The address, the number in E.164, or the username, as Cloudeko IAM normalized it.', `verified` BOOLEAN NOT NULL, `primary` BOOLEAN NOT NULL COMMENT 'Whether the account prefers it among its identifiers; the caller sets it.', `claim` VARCHAR(340) NOT NULL COMMENT 'The kind and the value, as email:anne@acme.dev, once the identifier is verified, so that no two verified
identifiers hold one value; the identifier''s own name while it is not verified, so that any account can add a value
without learning or blocking whether another holds it.', CONSTRAINT `pk_iam_identifier` PRIMARY KEY (`uid`));

CREATE UNIQUE INDEX `ux_iam_identifier_name` ON `iam_identifier` (`name`);

CREATE INDEX `ix_iam_identifier_parent` ON `iam_identifier` (`parent`);

CREATE INDEX `ix_iam_identifier_kind_value` ON `iam_identifier` (`kind`, `value`);

CREATE UNIQUE INDEX `ux_iam_identifier_claim` ON `iam_identifier` (`claim`);

ALTER TABLE `iam_identifier` COMMENT = 'An identifier of an account: the resource iam.cloudeko.dev/Identifier, under its account.';

CREATE TABLE `iam_factor` (`uid` UUID NOT NULL DEFAULT (UUID()), `name` VARCHAR(255) COLLATE utf8mb4_bin NOT NULL, `parent` VARCHAR(255) COLLATE utf8mb4_bin NULL, `display_name` VARCHAR(255) NULL, `labels` JSON NOT NULL DEFAULT '{}', `revision` BIGINT NOT NULL DEFAULT 1, `create_time` DATETIME(6) NOT NULL DEFAULT (UTC_TIMESTAMP(6)), `update_time` DATETIME(6) NOT NULL DEFAULT (UTC_TIMESTAMP(6)), `delete_time` DATETIME(6) NULL, `purge_time` DATETIME(6) NULL, `kind` ENUM('KIND_UNSPECIFIED', 'PASSWORD', 'TOTP', 'PASSKEY', 'RECOVERY_CODES', 'PROVIDER') NOT NULL, `state` ENUM('STATE_UNSPECIFIED', 'PENDING', 'ACTIVE') NOT NULL COMMENT 'PENDING while it is enrolled, then ACTIVE.', `secret` LONGBLOB NOT NULL COMMENT 'The password''s Argon2id hash, the TOTP secret encrypted, the passkey''s credential, the recovery codes'' MACs, or the
provider account as its sign-in proved it.', `credential_id` VARCHAR(255) NOT NULL COMMENT 'A passkey''s credential id, or the provider and the id of a provider account, as google:1093...; empty for the
others.', `counter` BIGINT NOT NULL COMMENT 'A passkey''s signature counter, or the last TOTP step that signed in.', `user_verified` BOOLEAN NOT NULL COMMENT 'Whether a passkey verified its user when it was registered.', `expire_time` DATETIME(6) NULL COMMENT 'When a password expires. An exchange takes an expired password only when it also enrols a new one. Null for a
password that does not expire, and for the other kinds.', CONSTRAINT `pk_iam_factor` PRIMARY KEY (`uid`));

CREATE UNIQUE INDEX `ux_iam_factor_name` ON `iam_factor` (`name`);

CREATE INDEX `ix_iam_factor_parent` ON `iam_factor` (`parent`);

CREATE INDEX `ix_iam_factor_credential_id` ON `iam_factor` (`credential_id`);

ALTER TABLE `iam_factor` COMMENT = 'A factor of an account: the resource iam.cloudeko.dev/Factor, under its account.';

CREATE TABLE `iam_session` (`uid` UUID NOT NULL DEFAULT (UUID()), `name` VARCHAR(255) COLLATE utf8mb4_bin NOT NULL, `parent` VARCHAR(255) COLLATE utf8mb4_bin NULL, `display_name` VARCHAR(255) NULL, `labels` JSON NOT NULL DEFAULT '{}', `revision` BIGINT NOT NULL DEFAULT 1, `create_time` DATETIME(6) NOT NULL DEFAULT (UTC_TIMESTAMP(6)), `update_time` DATETIME(6) NOT NULL DEFAULT (UTC_TIMESTAMP(6)), `delete_time` DATETIME(6) NULL, `purge_time` DATETIME(6) NULL, `expire_time` DATETIME(6) NOT NULL, `idle_expire_time` DATETIME(6) NOT NULL, CONSTRAINT `pk_iam_session` PRIMARY KEY (`uid`));

CREATE UNIQUE INDEX `ux_iam_session_name` ON `iam_session` (`name`);

CREATE INDEX `ix_iam_session_parent` ON `iam_session` (`parent`);

ALTER TABLE `iam_session` COMMENT = 'A session of an account: the resource iam.cloudeko.dev/Session, under its account.';

CREATE TABLE `iam_provider_link` (`factor` VARCHAR(255) COLLATE utf8mb4_bin NOT NULL COMMENT 'The factor.', `provider` VARCHAR(63) NOT NULL COMMENT 'The name of the provider in the options, such as google.', `account_id` VARCHAR(255) NOT NULL COMMENT 'The id of the account at the provider.', CONSTRAINT `pk_iam_provider_link` PRIMARY KEY (`factor`));

CREATE UNIQUE INDEX `ux_iam_provider_link_provider_account_id` ON `iam_provider_link` (`provider`, `account_id`);

ALTER TABLE `iam_provider_link` COMMENT = 'The account at a provider that a factor of the kind PROVIDER links. The provider and the id are unique together, so
that no account at a provider is linked to two accounts. It goes with its factor.';

CREATE TABLE `iam_refresh_token` (`id` VARCHAR(36) NOT NULL COMMENT 'The id of the token, before the dot in the token.', `session` VARCHAR(255) COLLATE utf8mb4_bin NOT NULL COMMENT 'The session.', `mac` LONGBLOB NOT NULL COMMENT 'The MAC of the token''s secret, which the MAC key of the options signs.', `create_time` DATETIME(6) NOT NULL DEFAULT (UTC_TIMESTAMP(6)), `use_time` DATETIME(6) NULL COMMENT 'When a refresh traded the token for the next; unset while it works.', CONSTRAINT `pk_iam_refresh_token` PRIMARY KEY (`id`));

CREATE INDEX `ix_iam_refresh_token_session` ON `iam_refresh_token` (`session`);

ALTER TABLE `iam_refresh_token` COMMENT = 'A refresh token of a session. A refresh trades it for the next, so a token works once; one that comes back after its
trade ends its session. It goes with its session.';

CREATE TABLE `iam_exchange` (`id` VARCHAR(36) NOT NULL, `definition` VARCHAR(63) NOT NULL, `account` VARCHAR(255) COLLATE utf8mb4_bin NULL COMMENT 'The account; unset for an exchange that names no account that exists.', `identifier` VARCHAR(255) NULL COMMENT 'The identifier that the exchange started with, if any.', `revision` BIGINT NOT NULL, `stage` INT NOT NULL COMMENT 'The stage of the definition that the exchange is in.', `proofs` JSON NOT NULL COMMENT 'What the answers of the stage have proven, as JSON.', `answers` INT NOT NULL, `expire_time` DATETIME(6) NOT NULL, `nonce` LONGBLOB NULL COMMENT 'The random nonce of the stage, which a passkey answer signs, and when it, and what the verifiers keep with it, stop
working.', `nonce_expire_time` DATETIME(6) NULL, `state` JSON NOT NULL COMMENT 'What the verifiers keep for the stage, such as the MAC of the code that was sent, as JSON by the name of the
answer.', `factor` VARCHAR(255) NULL COMMENT 'The factor that the exchange enrolls, if any.', `request_id` VARCHAR(64) NULL COMMENT 'The id of the last answer''s request, and the exchange that it returned.', `response` LONGBLOB NULL, `done` BOOLEAN NOT NULL COMMENT 'Whether the exchange is done; a done exchange takes no answers.', `provider_account` LONGBLOB NULL COMMENT 'The account at a provider that the exchange creates an account for, as a ProviderAccount.', CONSTRAINT `pk_iam_exchange` PRIMARY KEY (`id`));

ALTER TABLE `iam_exchange` COMMENT = 'An exchange in progress. It is not a resource: only the Authentication service reads and writes it.';

CREATE TABLE `iam_declaration` (`id` VARCHAR(36) NOT NULL, `declaration` LONGBLOB NOT NULL COMMENT 'The cloudeko.iam.schema.v1.Declaration, serialized.', `store_id` VARCHAR(26) NOT NULL COMMENT 'The OpenFGA store of the grants.', `model_id` VARCHAR(26) NOT NULL COMMENT 'The authorization model that the declaration wrote to the store.', `create_time` DATETIME(6) NOT NULL DEFAULT (UTC_TIMESTAMP(6)), `previous_id` VARCHAR(36) NOT NULL COMMENT 'The id of the declaration that was the latest when this one was written; empty for the first.', CONSTRAINT `pk_iam_declaration` PRIMARY KEY (`id`));

CREATE UNIQUE INDEX `ux_iam_declaration_previous_id` ON `iam_declaration` (`previous_id`);

ALTER TABLE `iam_declaration` COMMENT = 'A declaration that cloudeko.iam.schema.v1.Schema wrote, with the store of grants and the model that it wrote for it.
Each declaration is written on the one that was the latest, and no two on the same one. The latest is the one that no
other is written on, and every service reads it.';

CREATE TABLE `iam_node` (`name` VARCHAR(256) COLLATE utf8mb4_bin NOT NULL COMMENT 'The resource''s name, which is also its object in OpenFGA, such as
acme.dev/Project:organizations/acme/projects/ledger.', `type` VARCHAR(254) NOT NULL COMMENT 'The declared type, such as acme.dev/Project.', `parent` VARCHAR(256) COLLATE utf8mb4_bin NULL COMMENT 'The name of the resource it is under; unset for a resource at the top.', `create_time` DATETIME(6) NOT NULL DEFAULT (UTC_TIMESTAMP(6)), CONSTRAINT `pk_iam_node` PRIMARY KEY (`name`));

CREATE INDEX `ix_iam_node_parent` ON `iam_node` (`parent`);

CREATE INDEX `ix_iam_node_type` ON `iam_node` (`type`);

ALTER TABLE `iam_node` COMMENT = 'A resource that Cloudeko IAM knows: its type and the resource it is under. The application keeps the resource itself;
Cloudeko IAM keeps where it sits, so that grants reach it from its parents and nothing is made twice.';

ALTER TABLE `iam_key` ADD CONSTRAINT `fk_iam_key_resource` FOREIGN KEY (`resource`) REFERENCES `iam_node` (`name`) ON DELETE CASCADE;

ALTER TABLE `iam_key_version` ADD CONSTRAINT `fk_iam_key_version_parent` FOREIGN KEY (`parent`) REFERENCES `iam_key` (`name`) ON DELETE CASCADE;

ALTER TABLE `iam_account` ADD CONSTRAINT `fk_iam_account_resource` FOREIGN KEY (`resource`) REFERENCES `iam_node` (`name`) ON DELETE CASCADE;

ALTER TABLE `iam_identifier` ADD CONSTRAINT `fk_iam_identifier_parent` FOREIGN KEY (`parent`) REFERENCES `iam_account` (`name`) ON DELETE CASCADE;

ALTER TABLE `iam_factor` ADD CONSTRAINT `fk_iam_factor_parent` FOREIGN KEY (`parent`) REFERENCES `iam_account` (`name`) ON DELETE CASCADE;

ALTER TABLE `iam_session` ADD CONSTRAINT `fk_iam_session_parent` FOREIGN KEY (`parent`) REFERENCES `iam_account` (`name`) ON DELETE CASCADE;

ALTER TABLE `iam_provider_link` ADD CONSTRAINT `fk_iam_provider_link_factor` FOREIGN KEY (`factor`) REFERENCES `iam_factor` (`name`) ON DELETE CASCADE;

ALTER TABLE `iam_refresh_token` ADD CONSTRAINT `fk_iam_refresh_token_session` FOREIGN KEY (`session`) REFERENCES `iam_session` (`name`) ON DELETE CASCADE;

ALTER TABLE `iam_exchange` ADD CONSTRAINT `fk_iam_exchange_account` FOREIGN KEY (`account`) REFERENCES `iam_account` (`name`) ON DELETE CASCADE;

ALTER TABLE `iam_node` ADD CONSTRAINT `fk_iam_node_parent` FOREIGN KEY (`parent`) REFERENCES `iam_node` (`name`) ON DELETE RESTRICT;

CREATE TRIGGER `rw_iam_key` BEFORE UPDATE ON `iam_key` FOR EACH ROW BEGIN
  SET NEW.`revision` = (OLD.`revision` + 1);
  SET NEW.`update_time` = (UTC_TIMESTAMP(6));
END;

CREATE TRIGGER `rw_iam_key_version` BEFORE UPDATE ON `iam_key_version` FOR EACH ROW BEGIN
  SET NEW.`revision` = (OLD.`revision` + 1);
  SET NEW.`update_time` = (UTC_TIMESTAMP(6));
END;

CREATE TRIGGER `rw_iam_account` BEFORE UPDATE ON `iam_account` FOR EACH ROW BEGIN
  SET NEW.`revision` = (OLD.`revision` + 1);
  SET NEW.`update_time` = (UTC_TIMESTAMP(6));
END;

CREATE TRIGGER `rw_iam_identifier` BEFORE UPDATE ON `iam_identifier` FOR EACH ROW BEGIN
  SET NEW.`revision` = (OLD.`revision` + 1);
  SET NEW.`update_time` = (UTC_TIMESTAMP(6));
END;

CREATE TRIGGER `rw_iam_factor` BEFORE UPDATE ON `iam_factor` FOR EACH ROW BEGIN
  SET NEW.`revision` = (OLD.`revision` + 1);
  SET NEW.`update_time` = (UTC_TIMESTAMP(6));
END;

CREATE TRIGGER `rw_iam_session` BEFORE UPDATE ON `iam_session` FOR EACH ROW BEGIN
  SET NEW.`revision` = (OLD.`revision` + 1);
  SET NEW.`update_time` = (UTC_TIMESTAMP(6));
END;
