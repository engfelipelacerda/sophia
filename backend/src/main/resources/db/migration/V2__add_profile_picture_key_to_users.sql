ALTER TABLE users
ADD COLUMN profile_picture_key VARCHAR(1024);

ALTER TABLE users
DROP COLUMN profile_picture_url;