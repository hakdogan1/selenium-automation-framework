package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import utils.ConfigReader;

/** The database of the practice API. */
public class PracticeDatabase {
  // The address is fixed: these tests can never open the database on the internet
  private static final String URL =
      "jdbc:postgresql://127.0.0.1:" + Integer.parseInt(ConfigReader.get("db.port")) + "/qapractice?connectTimeout=5";

  /** Changes that belong together. All of them use the same connection. */
  @FunctionalInterface
  public interface Changes {
    void run(Connection connection) throws SQLException;
  }

  /** Reads rows with a user that can only read. Each row is: column name and value as text. */
  public List<Map<String, String>> read(String sql, Object... values) throws SQLException {
    try (Connection connection = connect("reader")) {
      return read(connection, sql, values);
    }
  }

  public List<Map<String, String>> read(Connection connection, String sql, Object... values) throws SQLException {
    try (PreparedStatement statement = prepare(connection, sql, values);
        ResultSet result = statement.executeQuery()) {
      ResultSetMetaData columns = result.getMetaData();
      List<Map<String, String>> rows = new ArrayList<>();
      while (result.next()) {
        Map<String, String> row = new LinkedHashMap<>();
        for (int i = 1; i <= columns.getColumnCount(); i++) {
          row.put(columns.getColumnLabel(i), result.getString(i));
        }
        rows.add(row);
      }
      RowsTable.show(sql, rows);
      return rows;
    }
  }

  public void change(Connection connection, String sql, Object... values) throws SQLException {
    try (PreparedStatement statement = prepare(connection, sql, values)) {
      statement.executeUpdate();
    }
  }

  /** Tries changes with a user that can write, and always takes them back. So no data stays. */
  public void tryAsWriter(Changes changes) throws SQLException {
    tryChanges("writer", changes);
  }

  /** The same with the user that can only read. */
  public void tryAsReader(Changes changes) throws SQLException {
    tryChanges("reader", changes);
  }

  private void tryChanges(String user, Changes changes) throws SQLException {
    try (Connection connection = connect(user)) {
      connection.setAutoCommit(false);
      try {
        changes.run(connection);
      } finally {
        connection.rollback();
      }
    }
  }

  private Connection connect(String user) throws SQLException {
    return DriverManager.getConnection(URL, "qapractice_" + user, ConfigReader.get("db." + user + ".password"));
  }

  /** The values go to the ? signs, so a value can never become a part of the SQL. */
  private PreparedStatement prepare(Connection connection, String sql, Object... values) throws SQLException {
    PreparedStatement statement = connection.prepareStatement(sql);
    for (int i = 0; i < values.length; i++) {
      statement.setObject(i + 1, values[i]);
    }
    return statement;
  }
}
