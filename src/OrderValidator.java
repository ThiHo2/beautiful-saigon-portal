package com.beautifulsaigon.portal;

import java.util.Set;

public class OrderValidator {

  private static final Set<String> VALID_SWEETNESS_LEVELS = Set.of("0%", "25%", "50%", "75%", "100%");
  private static final Set<String> VALID_ICE_LEVELS = Set.of("0%", "25%", "50%", "75%", "100%");
  private static final int MAX_ITEM_QUANTITY = 20;
  private static final int MAX_NOTE_LENGTH = 120;

  public static boolean isValidOrderItem(String itemName, int quantity, String sweetness, String iceLevel, String customerNote) {
    if (itemName == null || itemName.trim().isEmpty()) {
      throw new IllegalArgumentException("Menu item name can not be empty.");
    }
    if (quantity < 1 || quantity > MAX_ITEM_QUANTITY) {
      throw new IllegalArgumentException("Quantity must be between 1 and " + MAX_ITEM_QUANTITY + ".");
    }
    if (!VALID_SWEETNESS_LEVELS.contains(sweetness)) {
      throw new IllegalArgumentException("Invalid sweetness level: " + sweetness);
    }
    if (!VALID_ICE_LEVELS.contains(iceLevel)) {
      throw new IllegalArgumentException("Invalid ice level: " + iceLevel);
    }
    if (customerNote != null && customerNote.length() > MAX_NOTE_LENGTH) {
      throw new IllegalArgumentException("Customer note exceeds " + MAX_NOTE_LENGTH + " characters.");
    }
    return true;
    }

  public static String sanitizeNote(String rawNote) {
    if (rawNote == null) {
      return "";
    }
    return rawNote.replaceAll("[<>\"'&]", "").trim();
  }
}
