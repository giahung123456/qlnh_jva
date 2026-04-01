package dao.itf;

import entity.DiningTable;

import java.util.List;

public interface TableDAO {

    boolean addTable(DiningTable table);

    List<DiningTable> getTables();

    boolean updateTable(DiningTable table);

    boolean deleteTable(int id);
}