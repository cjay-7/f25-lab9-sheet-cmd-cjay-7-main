package spreadsheet;

/**
 * This interface represents a spreadsheet that supports macro execution.
 * It extends the basic SpreadSheet interface and adds the ability to
 * execute macros (command objects) on the spreadsheet.
 */
public interface SpreadSheetWithMacro extends SpreadSheet {
  /**
   * Execute the given macro on this spreadsheet.
   *
   * @param macro the macro to execute
   * @throws IllegalArgumentException if the macro is null or cannot be executed
   */
  void executeMacro(SpreadSheetMacro macro) throws IllegalArgumentException;
}
