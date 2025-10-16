package org.jkiss.dbeaver.ext.gaussdb.model;

import org.jkiss.dbeaver.DBException;
import org.jkiss.dbeaver.ext.postgresql.model.PostgreTable;
import org.jkiss.dbeaver.ext.postgresql.model.PostgreTableContainer;
import org.jkiss.dbeaver.model.runtime.DBRProgressMonitor;

import java.sql.ResultSet;


public class GaussDBTable extends PostgreTable {

    public GaussDBTable(PostgreTableContainer container) {
        super(container);
    }

    public GaussDBTable(PostgreTableContainer container, ResultSet dbResult) {
        super(container, dbResult);
    }

    public GaussDBTable(DBRProgressMonitor monitor, PostgreTableContainer container, PostgreTable source, boolean persisted) throws DBException {
        super(monitor, container, source, persisted);
    }
}
