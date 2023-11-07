-- Flags expiry date to be passed and eligible for renewal

UPDATE `music_suite_profile`.`downloaded_content`
SET 
expiry_date = DATE_SUB(NOW(), INTERVAL 2 DAY)
WHERE profile_msisdn IN (60137627190, 60192563086)
AND bundle_id IS NULL
AND renewable = 1
AND activation_status IN (1,2);