package dao.itf;


import entity.MenuItem;

import java.util.List;

public interface MenuItemDAO {


        boolean createMenuItem(MenuItem item);

        List<MenuItem> getMenuItems();
        boolean updateMenuItem(MenuItem item);
        boolean deleteMenuItem(int id);
        List<MenuItem> searchMenuItem(String name);

}
