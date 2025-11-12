/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Milan
 */
public class Shift extends AbstractDomainObject {
    private int idShift;
    private Time timeFrom;
    private Time timeTo;
    private List<EmployeeShift> workers;

    public Shift() {
    }

    public Shift(int idShift, Time timeFrom, Time timeTo) {
        this.idShift = idShift;
        this.timeFrom = timeFrom;
        this.timeTo = timeTo;
    }

    public int getIdShift() {
        return idShift;
    }

    public void setIdShift(int idShift) {
        this.idShift = idShift;
    }

    public Time getTimeFrom() {
        return timeFrom;
    }

    public void setTimeFrom(Time timeFrom) {
        this.timeFrom = timeFrom;
    }

    public Time getTimeTo() {
        return timeTo;
    }

    public void setTimeTo(Time timeTo) {
        this.timeTo = timeTo;
    }

    public List<EmployeeShift> getWorkers() {
        return workers;
    }

    public void setWorkers(List<EmployeeShift> workers) {
        this.workers = workers;
    }

    @Override
    public List<AbstractDomainObject> getAll(ResultSet rs) throws SQLException {
        List<AbstractDomainObject> list = new ArrayList<>();
        while (rs.next()) {
            int id = rs.getInt("s.idShift");
            Time from = rs.getTime("s.timeFrom");
            Time to = rs.getTime("s.timeTo");
            list.add(new Shift(id, from, to));
        }
        return list;
    }

    @Override
    public String getTableName() {
        return "shift";
    }

    @Override
    public String getPrimaryKeyName() {
        return "idShift";
    }

    @Override
    public String getColumnNames() {
        return "timeFrom, timeTo";
    }

    @Override
    public String getInsertValues() {
        return String.format("'%s', '%s'", timeFrom.toString(), timeTo.toString());
    }

    @Override
    public String getUpdateValues() {
        return String.format("timeFrom='%s', timeTo='%s'", timeFrom.toString(), timeTo.toString());
    }

    @Override
    public String getPrimaryKey() {
        return "idShift = " + idShift;
    }

    @Override
    public String getAlias() {
        return "s";
    }

    @Override
    public String getJoinClause() {
        return ""; // no joins here
    }

    @Override
    public String getCondition() {
        return String.format("WHERE s.idShift = %d", idShift);
    }

    @Override
    public String getSearchCondition() {
        return "WHERE 1=1";
    }

    @Override
    public String getSelectColumns() {
        return "s.idShift, s.timeFrom, s.timeTo";
    }

    @Override
    public String toString() {
        return timeFrom.toString() + " - " + timeTo.toString();
    }
}
