DROP TRIGGER `rw_iam_factor`;

ALTER TABLE `iam_factor` ADD COLUMN `expire_time` DATETIME(6) NULL COMMENT 'When a password expires. An exchange takes an expired password only when it also enrols a new one. Null for a
password that does not expire, and for the other kinds.';

CREATE TRIGGER `rw_iam_factor` BEFORE UPDATE ON `iam_factor` FOR EACH ROW BEGIN
  SET NEW.`revision` = (OLD.`revision` + 1);
  SET NEW.`update_time` = (UTC_TIMESTAMP(6));
END;
