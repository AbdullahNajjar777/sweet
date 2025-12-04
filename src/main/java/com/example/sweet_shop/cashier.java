package com.example.sweet_shop;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;


public class cashier {

        @FXML
        private Button btnLogout;
    @FXML
    private void onLogout(ActionEvent event) {
        System.out.println("Logout clicked");   // بس للتجربة

        Main m = new Main();
        try {
            // رجوع إلى شاشة اللوج إن الأصلية (hello-view.fxml)
            m.changeScene("hello-view.fxml", 600, 400);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
        private Button btnMarkAsPaid;

        @FXML
        private Button btnRefresh;

        @FXML
        private Button btnSearch;

        @FXML
        private TableColumn<?, ?> colCashierId;

        @FXML
        private TableColumn<?, ?> colDate;

        @FXML
        private TableColumn<?, ?> colDelete;

        @FXML
        private TableColumn<?, ?> colEdit;

        @FXML
        private TableColumn<?, ?> colInvoiceId;

        @FXML
        private TableColumn<?, ?> colProduct;

        @FXML
        private TableColumn<?, ?> colStaffId;

        @FXML
        private TableColumn<?, ?> colStatus;

        @FXML
        private TableColumn<?, ?> colTotal;

        @FXML
        private Label lblCashier;

        @FXML
        private Label lblDateIssued;

        @FXML
        private Label lblSelectedInvoiceId;

        @FXML
        private Label lblServiceStaff;

        @FXML
        private Label lblStatusBadge;

        @FXML
        private Label lblTotalAmount;

        @FXML
        private TableView<?> tblInvoices;

        @FXML
        private TextField txtSearchInvoiceId;

        @FXML
        private AnchorPane vboxOrderItems;

    }






