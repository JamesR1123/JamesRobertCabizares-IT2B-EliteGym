package config;

import java.awt.*;
import java.util.Vector;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class TableDesign {

    public static void applyModernStyle(JTable table) {
        
        normalizeDefaultTableModel(table);
        table.setRowHeight(30);
        table.setFillsViewportHeight(true);
        table.setShowGrid(true);
        table.setGridColor(new Color(200, 200, 200));
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        // ---------------- Table header style ----------------
        JTableHeader header = table.getTableHeader();
        header.setBackground(new Color(255, 235, 150));
        header.setForeground(Color.BLACK);
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setReorderingAllowed(false);

        // Center header text
        ((DefaultTableCellRenderer) header.getDefaultRenderer())
                .setHorizontalAlignment(JLabel.CENTER);

        table.setFocusable(false);
        table.setRowSelectionAllowed(true);
        table.setColumnSelectionAllowed(false);
        table.setOpaque(false);

        Color rowColor = new Color(245, 245, 245);
        Color selectionColor = new Color(255, 235, 150);

        // ---------------- Cell renderer for rows ----------------
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (isSelected) {
                    c.setBackground(selectionColor);
                    c.setForeground(Color.BLACK);
                } else {
                    c.setBackground(rowColor);
                    c.setForeground(Color.BLACK);
                }
                setHorizontalAlignment(CENTER);
                return c;
            }
        });

        // ---------------- Border including header ----------------
        Container parent = table.getParent();
        if (parent instanceof JViewport) {
            JViewport viewport = (JViewport) parent;
            Container grandParent = viewport.getParent();
            if (grandParent instanceof JScrollPane) {
                JScrollPane scrollPane = (JScrollPane) grandParent;
                scrollPane.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80), 3));
            }
        }
    }


    public static void statusColor(JTable table, int columnIndex) {
        
        normalizeDefaultTableModel(table);
        
        
        if (columnIndex < 0 || columnIndex >= table.getColumnCount()) return;

        table.getColumnModel().getColumn(columnIndex).setCellRenderer(new DefaultTableCellRenderer() {
            Color rowColor = new Color(245, 245, 245);
            Color selectionColor = new Color(255, 235, 150);

            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                if (isSelected) c.setBackground(selectionColor);
                else c.setBackground(rowColor);

                if (value != null) {
                    switch (value.toString().toLowerCase()) {
                        case "approved": c.setForeground(new Color(76,175,80)); break;
                        case "declined": c.setForeground(new Color(244,67,54)); break;
                        case "available": c.setForeground(new Color(76,175,80)); break;
                        case "active": c.setForeground(new Color(76,175,80)); break;
                        case "inactive": c.setForeground(new Color(244,67,54)); break;
                        case "cancelled": c.setForeground(new Color(244,67,54)); break;
                        case "payment verification": c.setForeground(new Color(255,152,0)); break;
                        case "pending payment": c.setForeground(new Color(158,158,158)); break;
                        default: c.setForeground(new Color(255, 140, 0));
                    }
                } else c.setForeground(Color.BLACK);

                setHorizontalAlignment(CENTER);
                return c;
            }
        });
    }

    public static void statusColorByName(JTable table, String colName) {
        for (int i = 0; i < table.getColumnCount(); i++) {
            if (table.getColumnName(i).equalsIgnoreCase(colName)) {
                statusColor(table, i);
                return;
            }
        }
        System.out.println("Warning: Column '" + colName + "' not found.");
    }
    
     private static void normalizeDefaultTableModel(JTable table) {
        if (!(table.getModel() instanceof DefaultTableModel)) return;

        DefaultTableModel model = (DefaultTableModel) table.getModel();
        int columnCount = model.getColumnCount();
        @SuppressWarnings("rawtypes")
        Vector data = model.getDataVector();
        boolean fixed = false;

        for (int i = 0; i < data.size(); i++) {
            Object rowObj = data.get(i);
            if (!(rowObj instanceof Vector)) continue;

            @SuppressWarnings("rawtypes")
            Vector row = (Vector) rowObj;

            while (row.size() < columnCount) {
                row.add(null);
                fixed = true;
            }

            while (row.size() > columnCount) {
                row.remove(row.size() - 1);
                fixed = true;
            }
        }

        if (fixed) model.fireTableDataChanged();
    }
}

