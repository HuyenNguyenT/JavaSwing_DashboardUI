
package com.raven.swing;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;


public class Table extends JTable{

    public Table() {
        setShowHorizontalLines(true);
        setGridColor(new Color(230, 230,230));
        setRowHeight(40);
        getTableHeader().setReorderingAllowed(false);
        getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer(){
            @Override
            public Component getTableCellRendererComponent(JTable table, Object o, boolean bln, boolean blnl, int i, int il) {
                TableHeader header = new TableHeader(o + "");
                if(il==4){
                    header.setHorizontalAlignment(JLabel.CENTER);
                }
                return header;
            
            }
            
        });
        setDefaultRenderer(Object.class,new DefaultTableCellRenderer(){
            @Override
            public Component getTableCellRendererComponent(JTable jtable, Object o, boolean selected, boolean blnl, int i, int il) {
                if(il !=4){
                   Component com = super.getTableCellRendererComponent(jtable, o, blnl, blnl, i, il);
                   com.setBackground(Color.WHITE);
                    setBorder(noFocusBorder);
                    if(selected){
                      com.setForeground(new Color(13,113,182));
                    } else {
                       com.setForeground(new Color(102,102,102)); 
                    }
                    return com;
                }
                return new JLabel("Testing");
            }
            
        });
    }

    
}
