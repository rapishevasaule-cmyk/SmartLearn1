CREATE TABLE users (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL,
  role VARCHAR(10) NOT NULL
);
CREATE TABLE courses (
  id BIGSERIAL PRIMARY KEY,
  title VARCHAR(150) NOT NULL,
  description VARCHAR(2000) NOT NULL,
  category VARCHAR(60) NOT NULL
);
CREATE TABLE lessons (
  id BIGSERIAL PRIMARY KEY,
  course_id BIGINT NOT NULL REFERENCES courses(id) ON DELETE CASCADE,
  title VARCHAR(150) NOT NULL,
  content TEXT NOT NULL,
  position INT NOT NULL
);
CREATE TABLE enrollments (
  id BIGSERIAL PRIMARY KEY,
  user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  course_id BIGINT NOT NULL REFERENCES courses(id) ON DELETE CASCADE,
  progress INT NOT NULL DEFAULT 0 CHECK (progress BETWEEN 0 AND 100),
  UNIQUE (user_id, course_id)
);
INSERT INTO courses (title, description, category) VALUES
 ('Java негіздері', 'Айнымалылар, циклдар, ООП', 'Programming'),
 ('SQL кіріспе', 'SELECT, JOIN, индекстер', 'Database');
INSERT INTO lessons (course_id, title, content, position) VALUES
 (1, 'ООП принциптері', 'Инкапсуляция, мұрагерлік, полиморфизм және абстракция - ООП-тың төрт принципі.', 1),
 (2, 'SELECT сұрауы', 'SELECT кестеден деректерді оқиды, WHERE жолдарды сүзеді.', 1);
