import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;
import spreadsheet.SpreadSheet;
import spreadsheet.SpreadSheetMacro;
import spreadsheet.SpreadSheetWithMacro;
import spreadsheet.SpreadSheetWithMacroImpl;

/**
 * This class tests the SpreadSheetWithMacro implementation
 * to verify that the macro framework works correctly.
 */
public class SpreadSheetWithMacroTest {
  private SpreadSheetWithMacro sheet;

  /**
   * Setup method to initialize a new SpreadSheetWithMacroImpl before each test.
   */
  @Before
  public void setup() {
    sheet = new SpreadSheetWithMacroImpl();
  }

  /**
   * Simple test macro that sets a single cell to value 42.
   */
  private static class TestMacro implements SpreadSheetMacro {
    @Override
    public void execute(SpreadSheet sheet) throws IllegalArgumentException {
      sheet.set(0, 0, 42.0);
    }
  }

  @Test
  public void testBasicMacroExecution() {
    // Verify cell is initially empty
    assertTrue(sheet.isEmpty(0, 0));
    assertEquals(0.0, sheet.get(0, 0), 0.001);

    // Execute the macro
    SpreadSheetMacro macro = new TestMacro();
    sheet.executeMacro(macro);

    // Verify the macro set the value
    assertFalse(sheet.isEmpty(0, 0));
    assertEquals(42.0, sheet.get(0, 0), 0.001);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testNullMacro() {
    sheet.executeMacro(null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testNullSpreadSheetInConstructor() {
    new SpreadSheetWithMacroImpl(null);
  }

  @Test
  public void testBasicSpreadSheetOperations() {
    // Test that basic spreadsheet operations still work
    sheet.set(5, 10, 99.5);
    assertEquals(99.5, sheet.get(5, 10), 0.001);
    assertFalse(sheet.isEmpty(5, 10));
    assertTrue(sheet.isEmpty(5, 11));

    assertEquals(11, sheet.getWidth());
    assertEquals(6, sheet.getHeight());
  }

  @Test
  public void testMultipleMacroExecutions() {
    // Execute the same macro multiple times
    SpreadSheetMacro macro = new TestMacro();

    sheet.executeMacro(macro);
    assertEquals(42.0, sheet.get(0, 0), 0.001);

    // Execute again - should overwrite
    sheet.executeMacro(macro);
    assertEquals(42.0, sheet.get(0, 0), 0.001);
  }
}
