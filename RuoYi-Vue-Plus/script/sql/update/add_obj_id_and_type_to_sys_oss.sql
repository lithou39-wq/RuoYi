-- 为 sys_oss 表添加 obj_id 和 type 字段
-- 执行此脚本前请备份数据库

-- MySQL 版本
ALTER TABLE sys_oss ADD COLUMN obj_id bigint(20) DEFAULT NULL COMMENT '业务id' AFTER ext1;
ALTER TABLE sys_oss ADD COLUMN type varchar(50) DEFAULT NULL COMMENT '附件类型' AFTER obj_id;

-- 如果是 PostgreSQL，使用以下语句
-- ALTER TABLE sys_oss ADD COLUMN obj_id bigint DEFAULT NULL;
-- ALTER TABLE sys_oss ADD COLUMN type varchar(50) DEFAULT NULL;
-- COMMENT ON COLUMN sys_oss.obj_id IS '业务id';
-- COMMENT ON COLUMN sys_oss.type IS '附件类型';

-- 如果是 SQL Server，使用以下语句
-- ALTER TABLE sys_oss ADD obj_id bigint NULL;
-- ALTER TABLE sys_oss ADD type nvarchar(50) NULL;
-- EXEC sp_addextendedproperty 'MS_Description', N'业务id', 'SCHEMA', N'dbo', 'TABLE', N'sys_oss', 'COLUMN', N'obj_id';
-- EXEC sp_addextendedproperty 'MS_Description', N'附件类型', 'SCHEMA', N'dbo', 'TABLE', N'sys_oss', 'COLUMN', N'type';

-- 如果是 Oracle，使用以下语句
-- ALTER TABLE sys_oss ADD obj_id NUMBER(19) DEFAULT NULL;
-- ALTER TABLE sys_oss ADD type VARCHAR2(50) DEFAULT NULL;
-- COMMENT ON COLUMN sys_oss.obj_id IS '业务id';
-- COMMENT ON COLUMN sys_oss.type IS '附件类型';
