package spreadsheet;

/**
 * This class implements a spreadsheet that supports macro execution.
 * It delegates the basic spreadsheet operations to an underlying
 * SpreadSheet implementation and adds the ability to execute macros.
 */
public class SpreadSheetWithMacroImpl implements SpreadSheetWithMacro {
  private final SpreadSheet delegate;

  /**
   * Create a spreadsheet with macro support using the default
   * SparseSpreadSheet implementation.
   */
  public SpreadSheetWithMacroImpl() {
    this.delegate = new SparseSpreadSheet();
  }

  /**
   * Create a spreadsheet with macro support using the provided
   * spreadsheet implementation.
   *
   * @param sheet the underlying spreadsheet implementation to use
   * @throws IllegalArgumentException if sheet is null
   */
  public SpreadSheetWithMacroImpl(SpreadSheet sheet) throws IllegalArgumentException {
    if (sheet == null) {
      throw new IllegalArgumentException("SpreadSheet cannot be null");
    }
    this.delegate = sheet;
  }

  @Override
  public void executeMacro(SpreadSheetMacro macro) throws IllegalArgumentException {
    if (macro == null) {
      throw new IllegalArgumentException("Macro cannot be null");
    }
    macro.execute(this);
  }

  @Override
  public double get(int row, int col) throws IllegalArgumentException {
    return delegate.get(row, col);
  }

  @Override
  public void set(int row, int col, double value) throws IllegalArgumentException {
    delegate.set(row, col, value);
  }

  @Override
  public boolean isEmpty(int row, int col) throws IllegalArgumentException {
    return delegate.isEmpty(row, col);
  }

  @Override
  public int getWidth() {
    return delegate.getWidth();
  }

  @Override
  public int getHeight() {
    return delegate.getHeight();
  }
}
