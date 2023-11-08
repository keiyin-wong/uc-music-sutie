TRUNCATE TABLE `system_parameter`;

INSERT INTO `system_parameter` (`name`, `description`, `owner`, `value`) VALUES
('EXTERNAL_QUERY_BALANCE', '', '', 'false'),
('STEPDOWN_MODE_DOWNLOAD_CONTENT_ATTEMPT', '(none, immediate, next_day)', '', 'immediate'),
('STEPDOWN_MODE_DOWNLOAD_CONTENT', '(none, immediate, next_day)', '', 'immediate'),
('STEPDOWN_MODE_RENEW_CONTENT_ATTEMPT', '(none, immediate, next_day)', '', 'immediate'),
('STEPDOWN_MODE_RENEW_CONTENT', '(none, immediate, next_day)', '', 'immediate');
