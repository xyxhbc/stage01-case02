
# 任务

根据java语言springboot框架，开发一个学生信息管理系统，支持通过http请求进行学生信息的增删改查。只需要开发后台服务接口，不要考虑操作页面。

- 学生信息持久化在本地json文件中（默认 `students.json`）
- 接口要求：
    - `POST /student/add` 新增学生：对学号字段进行重复判断
    - `POST /student/modify` 修改学生信息
    - `GET /student/list` 学生列表，支持分页查询
    - `DELETE /student/remove` 根据学号删除学生

## 运行方式

1. 需要 JDK 17+ 与 Maven。
2. 在项目根目录执行：
   ```bash
   mvn spring-boot:run
   ```
3. 服务默认端口 `8080`，数据文件 `students.json` 会保存在项目根目录，可通过 `student.storage-file` 配置。

## 示例请求

- 新增：
  ```bash
  curl -X POST http://localhost:8080/student/add ^
    -H "Content-Type: application/json" ^
    -d "{\"student_number\":\"2025001\",\"student_name\":\"张三\",\"student_class\":\"一班\",\"birthdate\":\"2005-01-01\"}"
  ```
- 修改：
  ```bash
  curl -X POST http://localhost:8080/student/modify ^
    -H "Content-Type: application/json" ^
    -d "{\"student_number\":\"2025001\",\"student_name\":\"张三丰\",\"student_class\":\"二班\",\"birthdate\":\"2005-01-01\"}"
  ```
- 查询列表（分页参数默认 page=1,size=10）：
  ```bash
  curl "http://localhost:8080/student/list?page=1&size=10"
  ```
- 删除：
  ```bash
  curl -X DELETE "http://localhost:8080/student/remove?student_number=2025001"
  ```

# 学生信息字段

id  自增id

student_number 学号  

student_name  学生姓名

student_class 学生班级

birthdate 出生日期