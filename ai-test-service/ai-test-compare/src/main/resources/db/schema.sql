CREATE DATABASE IF NOT EXISTS price_compare
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

USE price_compare;

CREATE TABLE product (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(500) NOT NULL COMMENT '商品名称',
  platform VARCHAR(20) NOT NULL COMMENT 'jd/taobao/pdd',
  price DECIMAL(10,2) NOT NULL COMMENT '当前价格',
  spec_json JSON COMMENT '规格键值对',
  url VARCHAR(1000) NOT NULL COMMENT '原始链接',
  image_url VARCHAR(1000) COMMENT '商品图片',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  INDEX idx_platform (platform),
  FULLTEXT INDEX ft_name (name) WITH PARSER ngram
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE price_snapshot (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  product_id BIGINT NOT NULL,
  price DECIMAL(10,2) NOT NULL COMMENT '快照价格',
  captured_at DATETIME NOT NULL COMMENT '抓取时间',
  INDEX idx_product_captured (product_id, captured_at DESC),
  FOREIGN KEY (product_id) REFERENCES product(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE anonymous_user (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_token VARCHAR(64) NOT NULL UNIQUE COMMENT '匿名标识',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE comparison_group (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT NOT NULL COMMENT '关联 anonymous_user',
  name VARCHAR(200) NOT NULL COMMENT '比价组名称',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  deleted TINYINT DEFAULT 0 COMMENT '逻辑删除',
  INDEX idx_user (user_id),
  FOREIGN KEY (user_id) REFERENCES anonymous_user(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE comparison_item (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  group_id BIGINT NOT NULL,
  product_id BIGINT NOT NULL,
  sort_order INT DEFAULT 0 COMMENT '排序',
  UNIQUE KEY uk_group_product (group_id, product_id),
  FOREIGN KEY (group_id) REFERENCES comparison_group(id),
  FOREIGN KEY (product_id) REFERENCES product(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE crawl_queue (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  keyword VARCHAR(200) NOT NULL COMMENT '搜索关键词',
  status VARCHAR(20) DEFAULT 'pending' COMMENT 'pending/processing/done',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  processed_at DATETIME,
  INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
