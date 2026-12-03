package com.beautifulsaigon.portal;

public class OrderValidatorTest {
  public static void main(String[] args) {
    testValidCafeSuaDaOrder();
    testRejectsExcessiveQuantity();
    testRejectsInvalidSweetness();
    testSanitizesKitchenDisplayNote();
    System.out.println("All Beautiful Saigon order validation tests passed!");
  }

  private static void testValidCafeSuaDaOrder() {
    boolean result = OrderValidator.isValidOrderItem(
      "Ca Phe Sua Da", 2, "50%", "50%", "Extra coffee shot"
    );
    assert result : "Expected valid order to pass";
  }

  private static void testRejectsExcessiveQuantity() {
    try {
      OrderValidator.isValidOrderItem(
        "Banh Mi Thit Nuong", 25, "100%", "50%", ""
      );
      assert false : "Expected exception for quantity > 20";
    }
    catch (IllegalArgumentException expected) {
      // Expected behavior
    }
  }

  private static void testRejectsInvalidSweetness() {
    try {
      OrderValidator.isValidOrderItem(
        "Matcha Latte", 1, "200%", "50%", ""
      );
      assert false : "Expected exception for invalid sweetness level";
    }
    catch (IllegalArgumentException expected) {
      // Expected behavior
    }
  }

  private static void testSanitizesKitchenDisplayNote() {
    String cleaned = OrderValidator.sanitizeNote("<script>alert('xss')</script>No cilantro");
    assert !cleaned.contains("<") && !cleaned.contains(">") : "Unsafe characters were not stripped";
  }
}
