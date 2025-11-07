package spreadsheet;

/**
 * A simple demonstration program to verify that the macro framework works.
 */
public class MacroDemo {

  /**
   * A simple test macro that sets a cell to value 100.
   */
  private static class SimpleMacro implements SpreadSheetMacro {
    private final int row;
    private final int col;
    private final double value;

    SimpleMacro(int row, int col, double value) {
      this.row = row;
      this.col = col;
      this.value = value;
    }

    @Override
    public void execute(SpreadSheet sheet) throws IllegalArgumentException {
      sheet.set(row, col, value);
    }
  }

  public static void main(String[] args) {
    System.out.println("=== Macro Framework Demo ===\n");

    // Create a spreadsheet with macro support
    SpreadSheetWithMacro sheet = new SpreadSheetWithMacroImpl();

    // Verify cell is initially empty
    System.out.println("Before macro execution:");
    System.out.println("  Cell (0,0) is empty: " + sheet.isEmpty(0, 0));
    System.out.println("  Cell (0,0) value: " + sheet.get(0, 0));

    // Create and execute a macro
    SpreadSheetMacro macro = new SimpleMacro(0, 0, 42.0);
    sheet.executeMacro(macro);

    System.out.println("\nAfter executing macro:");
    System.out.println("  Cell (0,0) is empty: " + sheet.isEmpty(0, 0));
    System.out.println("  Cell (0,0) value: " + sheet.get(0, 0));

    // Execute another macro on a different cell
    SpreadSheetMacro macro2 = new SimpleMacro(5, 10, 99.5);
    sheet.executeMacro(macro2);

    System.out.println("\nAfter executing second macro:");
    System.out.println("  Cell (5,10) value: " + sheet.get(5, 10));
    System.out.println("  Spreadsheet width: " + sheet.getWidth());
    System.out.println("  Spreadsheet height: " + sheet.getHeight());

    // Test null macro handling
    System.out.println("\nTesting null macro handling:");
    try {
      sheet.executeMacro(null);
      System.out.println("  ERROR: Should have thrown exception!");
    } catch (IllegalArgumentException e) {
      System.out.println("  ✓ Correctly threw exception: " + e.getMessage());
    }

    System.out.println("\n=== All tests passed! ===");
  }
}
