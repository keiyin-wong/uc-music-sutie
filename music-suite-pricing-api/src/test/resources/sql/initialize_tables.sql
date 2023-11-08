DROP TABLE IF EXISTS system_parameter;
DROP TABLE IF EXISTS stepdown_charging_setting;
DROP TABLE IF EXISTS price;

CREATE TABLE `system_parameter` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `description` varchar(255) NOT NULL,
  `owner` varchar(255) NOT NULL,
  `value` text NOT NULL,
  `extended_parameter` blob DEFAULT NULL,
  `show` tinyint(4) DEFAULT 1 COMMENT '0 - hidden, 1 - visible'
);

CREATE TABLE `stepdown_charging_setting` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `price_id` int(11) NOT NULL,
  `action_code` int(11) DEFAULT NULL,
  `next_step_threshold` int(11) DEFAULT NULL COMMENT 'By day. For renewal, day from expiry. For download, 0 for immediate stepdown.',
  `next_step_sequence` int(11) DEFAULT NULL COMMENT 'Sort by sequence when threshold is same',
  `next_step_price_id` int(11) DEFAULT NULL,
  `next_step_duration` int(11) DEFAULT NULL,
  `next_step_duration_unit` varchar(10) DEFAULT 'DAY' COMMENT 'DAY, WEEK, MONTH, YEAR',
  `record_create_date` datetime DEFAULT NULL,
  `record_last_update` datetime DEFAULT NULL
);

CREATE TABLE `price` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) NOT NULL,
  `enabled` tinyint(4) NOT NULL DEFAULT 1 COMMENT '0 - false, 1 - true',
  `description` varchar(200) DEFAULT NULL,
  `value` int(11) NOT NULL DEFAULT 0 COMMENT 'Price value in cents',
  `is_stepdown` tinyint(1) NOT NULL DEFAULT 0,
  `action_code` bigint(20) DEFAULT NULL COMMENT 'Corresponding action_mapping.id, if exists',
  `external_id` varchar(50) DEFAULT NULL COMMENT 'Price related external id, if any',
  `record_create_date` datetime NOT NULL DEFAULT current_timestamp(),
  `record_last_update` datetime DEFAULT NULL
);


INSERT INTO `stepdown_charging_setting` 
(`price_id`, `action_code`, `next_step_threshold`, `next_step_sequence`, `next_step_price_id`, `next_step_duration`) VALUES
('1', '41', '0', '1', '2', '50'),
('1', '51', '0', '1', '2', '50'),
('1', '61', '0', '1', '2', '50'),
('1', '71', '0', '1', '2', '50');
 
insert  into `price`(`id`,`name`,`enabled`,`description`,`value`,`is_stepdown`,`action_code`,`external_id`,`record_create_date`,`record_last_update`) values 
(1,'Content Download Price (0.75)',1,'Normal content download price',75,0,51,'PRICEID1','2018-04-20 12:33:35',NULL),
(2,'Content Renewal Price (0.75)',1,'Normal content renewal',75,0,71,'PRICEID2','2019-03-04 14:27:33',NULL),
(3,'Content Download promo price (0.00)',1,'Promotion content download',0,1,51,'PRICEID3','2019-08-13 14:17:59',NULL),
(4,'Subscription Price (1.50)',1,'Subscription Price',150,0,1,'PRICEID4','2019-08-13 14:18:36',NULL),
(5,'Renewal Price (1.50)',1,'Subscription Renewal price',150,0,71,'PRICEID5','2019-08-13 14:18:50',NULL),
(6,'Renewal Price - stepdown (0.75)',1,'Subscription renewal price (stepdown)',1,1,71,'PRICEID6','2019-08-13 14:20:35',NULL),
(7,'Bundle Download Promo Price (0.00)',1,'Bundle Download Promo Price (0.00)',0,1,53,'PRICEID0','2020-02-18 18:58:26',NULL),
(8,'Bundle Download Price (1.50)',1,'Bundle Download Price (1.50)',150,0,53,'PRICEID150','2020-02-18 18:59:14',NULL),
(9,'Bundle Renewal Price (1.50)',1,'Bundle Renewal Price (1.50)',150,0,72,'PRICEID150','2020-02-18 18:59:43',NULL),

(10,'Stepdown price 1',1,'Stepdown value 50 for download',50,1,51,'PRICEID50','2020-02-18 18:59:43',NULL),
(11,'Stepdown price 2',1,'Stepdown value 300 for download',150,1,51,'PRICEID300','2020-02-18 18:59:43',NULL),
(12,'Stepdown price 3',1,'Stepdown value 38 for price ID 1, download attempt',38,1,41,'PRICEID38','2020-02-18 18:59:43',NULL),
(13,'Stepdown price 4',1,'Stepdown value 38 for price ID 1, download',38,1,51,'PRICEID38','2020-02-18 18:59:43',NULL),
(14,'Stepdown price 5',1,'Stepdown value 38 for price ID 1, renew attempt',38,1,61,'PRICEID38','2020-02-18 18:59:43',NULL),
(15,'Stepdown price 6',1,'Stepdown value 38 for price ID 1, renew',38,1,71,'PRICEID38','2020-02-18 18:59:43',NULL),

(50,'Legacy Content Download Price (0.50)',1,'Legacy content download price (0.50)',50,0,51,'PRICEID50','2019-10-16 18:29:30',NULL),
(51,'Legacy Content Download Price (0.75)',1,'Legacy content download price (0.75)',75,0,51,'PRICEID51','2019-10-16 18:30:00',NULL),
(52,'Legacy Content Download Price (1.00)',1,'Legacy content download price (1.00)',100,0,51,'PRICEID52','2019-10-16 18:30:58',NULL),
(53,'Legacy Content Download Price (0.99)',1,'Legacy content download price (0.99)',99,0,51,'PRICEID53','2019-10-16 19:50:17',NULL),
(54,'Legacy Content Download Price (1.50)',1,'Legacy content download price (1.50)',150,0,51,'PRICEID54','2019-10-16 19:50:17',NULL),
(55,'Legacy Content Download Price (2.00)',1,'Legacy content download price (2.00)',200,0,51,'PRICEID55','2019-10-16 19:50:17',NULL),
(56,'Legacy Content Download Price (3.00)',1,'Legacy content download price (3.00)',300,0,51,'PRICEID56','2019-10-16 19:50:17',NULL),
(57,'Legacy Content Download Price (3.50)',1,'Legacy content download price (3.50)',350,0,51,'PRICEID57','2019-10-16 19:50:17',NULL),
(58,'Legacy Content Download Price (5.00)',1,'Legacy content download price (5.00)',500,0,51,'PRICEID58','2019-10-16 19:50:17',NULL),
(60,'Legacy Content Renewal Price (0.50)',1,'Legacy Renewal download price (0.50)',50,0,71,'PRICEID60','2019-10-16 18:29:30',NULL),
(61,'Legacy Content Renewal Price (0.75)',1,'Legacy Renewal download price (0.75)',75,0,71,'PRICEID61','2019-10-16 18:30:00',NULL),
(62,'Legacy Content Renewal Price (1.00)',1,'Legacy Renewal download price (1.00)',100,0,71,'PRICEID62','2019-10-16 18:30:58',NULL),
(63,'Legacy Content Renewal Price (0.99)',1,'Legacy Renewal download price (0.99)',99,0,71,'PRICEID63','2019-10-16 19:50:17',NULL),
(64,'Legacy Content Renewal Price (1.50)',1,'Legacy Renewal download price (1.50)',150,0,71,'PRICEID64','2019-10-16 19:50:17',NULL),
(65,'Legacy Content Renewal Price (2.00)',1,'Legacy Renewal download price (2.00)',200,0,71,'PRICEID65','2019-10-16 19:50:17',NULL),
(66,'Legacy Content Renewal Price (3.00)',1,'Legacy Renewal download price (3.00)',300,0,71,'PRICEID66','2019-10-16 19:50:17',NULL),
(67,'Legacy Content Renewal Price (3.50)',1,'Legacy Renewal download price (3.50)',350,0,71,'PRICEID67','2019-10-16 19:50:17',NULL),
(68,'Legacy Content Renewal Price (5.00)',1,'Legacy Renewal download price (5.00)',500,0,71,'PRICEID68','2019-10-16 19:50:17',NULL),
(100,'Content Free Redemption Price (0.00)',1,'Content Free Redemption Price',0,0,51,'PRICEID100','2019-09-30 00:00:00',NULL);