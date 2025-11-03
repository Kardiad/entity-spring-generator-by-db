ALTER TABLE task ADD created_by INT;
ALTER TABLE ticketing.task ADD CONSTRAINT task_users_FK FOREIGN KEY (created_by) REFERENCES ticketing.users(id);
