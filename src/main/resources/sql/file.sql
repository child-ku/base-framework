-- 创建文件表
CREATE TABLE `file` (
  `file_id` varchar(64) NOT NULL COMMENT '文件ID',
  `file_name` varchar(255) NOT NULL COMMENT '文件名',
  `original_file_name` varchar(255) NOT NULL COMMENT '原始文件名',
  `file_size` bigint(20) NOT NULL COMMENT '文件大小(字节)',
  `file_type` varchar(50) NOT NULL COMMENT '文件类型',
  `file_path` varchar(500) NOT NULL COMMENT '文件存储路径',
  `file_url` varchar(500) NOT NULL COMMENT '文件访问URL',
  `upload_user_id` varchar(64) NOT NULL COMMENT '上传用户ID',
  `upload_time` datetime NOT NULL COMMENT '上传时间',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态(0:删除,1:正常)',
  PRIMARY KEY (`file_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='文件表';

-- 添加索引
CREATE INDEX `idx_file_upload_user_id` ON `file` (`upload_user_id`);
CREATE INDEX `idx_file_upload_time` ON `file` (`upload_time`);