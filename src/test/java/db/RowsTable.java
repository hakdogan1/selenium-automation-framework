package db;

import io.qameta.allure.Allure;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Shows the rows of the database as a table, in the console and in the Allure report. */
final class RowsTable {
  private static final int MOST_ROWS = 5;

  private RowsTable() {}

  static void show(String sql, List<Map<String, String>> rows) {
    String text = sql.strip() + "\n\n" + table(rows);
    System.out.println("\n" + text);
    Allure.attachment("Database rows", text);
  }

  private static String table(List<Map<String, String>> rows) {
    if (rows.isEmpty()) {
      return "No rows\n";
    }
    List<String> names = List.copyOf(rows.getFirst().keySet());
    List<List<String>> lines = new ArrayList<>();
    lines.add(names);
    rows.stream().limit(MOST_ROWS).forEach(row -> lines.add(names.stream().map(name -> String.valueOf(row.get(name))).toList()));

    StringBuilder table = new StringBuilder();
    for (List<String> line : lines) {
      for (int column = 0; column < names.size(); column++) {
        int index = column;
        int width = lines.stream().mapToInt(cells -> cells.get(index).length()).max().orElse(0);
        table.append("| ").append(line.get(column)).append(" ".repeat(width - line.get(column).length() + 1));
      }
      table.append("|\n");
    }
    if (rows.size() > MOST_ROWS) {
      table.append("... and ").append(rows.size() - MOST_ROWS).append(" more\n");
    }
    return table.toString();
  }
}
