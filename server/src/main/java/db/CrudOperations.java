/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package db;

import domen.ApstraktniDomenskiObjekat;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author Administrator
 */
public interface CrudOperations<T> {
    ArrayList<T> select(T ado) throws SQLException;
    Statement insert(T ado) throws SQLException;
    void update(T ado) throws SQLException;
    void delete(T ado) throws SQLException;
    
}
