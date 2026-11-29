<?php
class Student {
  private $studentName;
  private $courseName;
  private $yearLevel;

  public function setStudentName($name) {
    $this->studentName = $name;
  }

  public function getStudentName() {
    return $this->studentName;
  }

  public function setCourseName($course) {
    $this->courseName = $course;
  }

  public function getCourseName() {
    return $this->courseName;
  }

  public function setYearLevel($year) {
    $this->yearLevel = $year;
  }

  public function getYearLevel() {
    return $this->yearLevel;
  }

  public function getStudentDetails() {
    return "Name: " . $this->getStudentName() . "<br>" .
           "Course: " . $this->getCourseName() . "<br>" .
           "Year Level: " . $this->getYearLevel();
  }
}

// Handling the form submission
if ($_SERVER["REQUEST_METHOD"] == "POST") {
  $name = $_POST["name"];
  $course = $_POST["course"];
  $year = $_POST["year"];

  $student = new Student();
  $student->setStudentName($name);
  $student->setCourseName($course);
  $student->setYearLevel($year);

  echo "<h2>Student Information:</h2>";
  echo $student->getStudentDetails();
}
?>

<!DOCTYPE html>
<html>
<head>
<title>Student Information Form</title>
<style>
  form {
    width: 300px;
    margin: 0 auto;
    text-align: center;
  }
  input {
    margin: 5px;
  }
</style>
</head>
<body>

<form method="post">
  Name: <input type="text" name="name"><br>
  Course: <input type="text" name="course"><br>
  Year Level: <input type="number" name="year"><br>
  <input type="submit" value="Submit">
</form>

</body>
</html>