<?php
class Book {
  private $bookTitle;
  private $authorName;
  private $bookStatus = "Available"; // Default status

  public function setDetails($title, $author) {
    $this->bookTitle = $title;
    $this->authorName = $author;
  }

  public function borrowBook() {
    $this->bookStatus = "Borrowed";
  }

  public function returnBook() {
    $this->bookStatus = "Returned"; // Corrected status
  }

  public function getDetails() {
    return "Title: " . $this->bookTitle . "<br>" .
           "Author: " . $this->authorName . "<br>" .
           "Status: " . $this->bookStatus;
  }

  public function getStatus() {
        return $this->bookStatus;
  }
}

// Handling the form submission
if ($_SERVER["REQUEST_METHOD"] == "POST") {
  $title = $_POST["title"];
  $author = $_POST["author"];

  $book = new Book();
  $book->setDetails($title, $author);

  if (isset($_POST["borrow"])) {
    $book->borrowBook();
  }

  if (isset($_POST["return"])) {
    $book->returnBook();
  }

  echo "<h2>Book Information:</h2>";
  echo $book->getDetails();
}
?>

<!DOCTYPE html>
<html>
<head>
  <title>Library Book Management</title>
  <style>
    form {
      width: 300px;
      margin: 0 auto;
      text-align: center;
    }
    .borrow {
      background-color: blue;
      color: white;
    }
    .return {
      background-color: orange;
      color: white;
    }
  </style>
</head>
<body>

<form method="post">
  Book Title: <input type="text" name="title"><br>
  Author Name: <input type="text" name="author"><br>
  <input type="submit" name="borrow" value="Borrow" class="borrow">
  <input type="submit" name="return" value="Return" class="return">
</form>

</body>
</html>