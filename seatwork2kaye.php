<?php
class Product {
  private $productName;
  private $price;
  private $quantity;

  public function setDetails($name, $price, $quantity) {
    $this->productName = $name;
    $this->price = $price;
    $this->quantity = $quantity;
  }

  public function getDetails() {
    return "Product: " . $this->productName . "<br>" .
           "Price: $" . $this->price . "<br>" .
           "Quantity: " . $this->quantity;
  }

  public function calculateTotal() {
    return $this->price * $this->quantity;
  }
}

// Handling the form submission
if ($_SERVER["REQUEST_METHOD"] == "POST") {
  $product = $_POST["product"];
  $price = $_POST["price"];
  $quantity = $_POST["quantity"];

  $myProduct = new Product();
  $myProduct->setDetails($product, $price, $quantity);

  echo "<h2>Product Details:</h2>";
  echo $myProduct->getDetails() . "<br>";
  echo "Total Cost: $" . $myProduct->calculateTotal();
}
?>

<!DOCTYPE html>
<html>
<head>
<title>Product Inventory Form</title>
<style>
  table {
    margin: 0 auto;
  }
  td {
    padding: 5px;
    text-align: left;
  }
</style>
</head>
<body>

<form method="post">
  <table>
    <tr>
      <td>Product Name:</td>
      <td><input type="text" name="product"></td>
    </tr>
    <tr>
      <td>Price:</td>
      <td><input type="number" name="price"></td>
    </tr>
    <tr>
      <td>Quantity:</td>
      <td><input type="number" name="quantity"></td>
    </tr>
    <tr>
      <td colspan="2" style="text-align: center;">
        <input type="submit" value="Submit">
      </td>
    </tr>
  </table>
</form>

</body>
</html>