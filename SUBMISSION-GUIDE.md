# Submission Guide

## A. Run and test

```bash
cd student-management
mvn clean test
mvn spring-boot:run
```
(or press the green ▶ next to `main` in `StudentManagementApplication.java` in IntelliJ IDEA)

Wait for `Tomcat started on port 8080`.

## B. Capture the five real Postman screenshots

1. Import `postman/Student-Management-API.postman_collection.json` into Postman.
2. Run the requests **in order**. Click **Send** for each one:
   1. Add Student (POST): `201 Created`
   2. Get All Students (GET): `200 OK`
   3. Get Student by ID (GET): `200 OK`
   4. Update Student (PUT): `200 OK`
   5. Delete Student (DELETE): `200 OK`
3. For each request, make one screenshot that shows: the **method and URL**, the **request body** (for POST/PUT), the **status code** and the **response body**.
4. Save them in the `screenshots/` folder with these names:
   - `01-add-student.png`
   - `02-get-all-students.png`
   - `03-get-student-by-id.png`
   - `04-update-student.png`
   - `05-delete-student.png`
5. Open `Assignment-Report.md` and replace each `[SCREENSHOT n PLACEHOLDER ...]` line with:
   ```markdown
   ![Add Student](screenshots/01-add-student.png)
   ```
   (use the matching file name for each section)
6. Optional: export the report to PDF (e.g. open it in VS Code or IntelliJ with a Markdown preview and print to PDF) if your teacher asks for a PDF.

If you re-run requests, restart the app first. Data is stored in memory, so a repeated POST with ID 1 returns `409 Conflict`.

## C. Upload to GitHub

1. Create a new **public** (or as your teacher requires) repository on GitHub named `student-management`. Do not add a README or .gitignore on GitHub (the project already has them).
2. In the project folder, run:
   ```bash
   git init
   git add .
   git commit -m "Student Management REST API using Spring Boot"
   git branch -M main
   git remote add origin https://github.com/<your-username>/student-management.git
   git push -u origin main
   ```
3. Refresh the GitHub page and check that `src/`, `pom.xml`, `README.md`, `postman/`, `screenshots/` and `Assignment-Report.md` are there, and that `target/` and `.idea/` are not.
4. Add your screenshots and the edited report (step B) and push again:
   ```bash
   git add .
   git commit -m "Add Postman screenshots and report"
   git push
   ```

## D. Submit

1. Copy the GitHub repository URL, e.g. `https://github.com/<your-username>/student-management`.
2. Submit it as your teacher instructs (and attach the report PDF/Markdown if asked).
3. Before submitting, check the list:
   - [ ] App starts without errors
   - [ ] All 5 requests work in Postman
   - [ ] 5 real screenshots inserted in the report
   - [ ] Repository link opens correctly
