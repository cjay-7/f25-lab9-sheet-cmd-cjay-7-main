package spreadsheet;

/**
 * This interface represents a macro that can be executed on a spreadsheet.
 * A macro encapsulates a specific operation or sequence of operations
 * that can be performed on a spreadsheet without modifying the spreadsheet
 * class itself. This follows the Command design pattern.
 */
public interface SpreadSheetMacro {
  /**
   * Execute this macro on the given spreadsheet.
   *
   * @param sheet the spreadsheet on which to execute this macro
   * @throws IllegalArgumentException if the macro cannot be executed
   *                                  due to invalid parameters or state
   */
  void execute(SpreadSheet sheet) throws IllegalArgumentException;
}
