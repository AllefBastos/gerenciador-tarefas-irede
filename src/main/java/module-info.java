module com.todolist.todolistjfx {
    requires javafx.controls;
    requires javafx.fxml;

    requires java.sql;
    requires mysql.connector.j;


    opens com.todolist.todolistjfx to javafx.fxml;
    opens com.todolist.todolistjfx.controller to javafx.fxml;
    opens com.todolist.todolistjfx.model to javafx.base;
    exports com.todolist.todolistjfx;
}