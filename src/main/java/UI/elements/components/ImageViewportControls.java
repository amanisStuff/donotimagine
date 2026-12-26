/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package UI.elements.components;

import java.awt.Component;
import java.awt.Dimension;
import java.util.List;
import java.util.function.Consumer;
import javax.swing.DefaultBoundedRangeModel;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JPanel;
import javax.swing.SpringLayout;
import javax.swing.SwingUtilities;
import utilities.imageFilters.FilterFactory;
import utilities.imageFilters.ImageFilterTypes;

/**
 *
 * @author Amani Kherraz
 */
public class ImageViewportControls extends javax.swing.JPanel {

    /**
     * Creates new form imageViewportControlls
     */
    private List<String> availableFilters = FilterFactory.getAvailableFilters();
    private JPanel filterContainer;
    private Consumer<Integer> removeFilterButtonClicked = (index) -> {
    };

    public void setRemoveFilterButtonClicked(Consumer<Integer> removeFilterButtonClicked) {
        this.removeFilterButtonClicked = removeFilterButtonClicked;
    }

    public ImageViewportControls() {
        initComponents();
        filterContainer = new JPanel();
        filterContainer.setLayout(new SpringLayout());
        String[] availableFiltersArray = availableFilters.toArray(new String[0]);
        System.out.println(availableFilters.size());
        filterList.setModel(new DefaultComboBoxModel(availableFiltersArray));
        this.filterIntecitySlider.setModel(new DefaultBoundedRangeModel(50, 1, 0, 101));
        this.filterIntecitySlider.addChangeListener((e) -> {
            SliderLabel.setText(filterIntecitySlider.getValue() + "%");
            filterintensityaction.accept(filterIntecitySlider.getValue());
        });

        filtersPanel.setViewportView(filterContainer);
    }

    public void addFilter(String name, int value) {
        FilterPanel filterPanel = new FilterPanel(name, value);

        this.filterContainer.add(filterPanel);
        filterPanel.setRemoveFilterAction(() -> {
            int index = filterContainer.getComponentZOrder(filterPanel);
            removeFilterButtonClicked.accept(index);
            removeFilter(index);
        });
        recalculateFilterConstraints();
        this.filterContainer.revalidate();
        filterContainer.repaint();
    }

    public void removeFilter(int index) {
        this.filterContainer.remove(index);
        recalculateFilterConstraints();
        this.filterContainer.revalidate();
        filterContainer.repaint();

    }

    private void recalculateFilterConstraints() {
        SpringLayout filterConLayout = (SpringLayout) this.filterContainer.getLayout();

        int filConCount = filterContainer.getComponents().length;
        filterContainer.setPreferredSize(new Dimension(0, filConCount * 44 + 4));
        for (int i = 0; i < filConCount;
                i++) {
            Component current = filterContainer.getComponents()[i];
            current.setBounds(0, 0, 250, 50);
            filterConLayout.putConstraint(SpringLayout.NORTH, current, i * 44 + 4, SpringLayout.NORTH, filterContainer);
            filterConLayout.putConstraint(SpringLayout.WEST, current, 4, SpringLayout.WEST, filterContainer);
            filterConLayout.putConstraint(SpringLayout.HEIGHT, current, 40, SpringLayout.NORTH, filterContainer);

            SwingUtilities.invokeLater(() -> {
                System.out.println("pref=" + current.getPreferredSize()
                        + " size=" + current.getSize());
            });

        }

        filterContainer.setSize(0, filConCount * 25);
    }

    private Consumer<Integer> filterintensityaction = (intger) -> {
    };
    private String selectedFilter = FilterFactory.getAvailableFilters().getFirst();
    //add runners for the rest
    private Runnable addFilterAction = () -> {
    };
    private Runnable loadBulkAction = () -> {
    };
    private Runnable loadVideoAction = () -> {
    };
    private Consumer<Boolean> toggleRandomAction = (ischecked) -> {
    };

    public void setAddFilterAction(Runnable addFilterAction) {
        this.addFilterAction = addFilterAction;
    }

    public void setLoadBulkAction(Runnable loadBulkAction) {
        this.loadBulkAction = loadBulkAction;
    }

    public void setLoadVideoAction(Runnable loadVideoAction) {
        this.loadVideoAction = loadVideoAction;
    }

    public void setToggleRandomAction(Consumer<Boolean> toggleRandomAction) {
        this.toggleRandomAction = toggleRandomAction;
    }

    public ImageFilterTypes getFilterType() {
        int itemIndex = filterList.getSelectedIndex();
        String itemName = availableFilters.get(itemIndex);
        return ImageFilterTypes.valueOf(itemName);
    }

    public String getSelectedFilter() {
        return selectedFilter;
    }

    public int getFilterIntencity() {
        return filterIntecitySlider.getValue();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        filtersPanel = new javax.swing.JScrollPane();
        imageCountTitle = new javax.swing.JLabel();
        imageCountValue = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        filterList = new javax.swing.JComboBox<>();
        addFilterButton = new javax.swing.JButton();
        filterIntecitySlider = new javax.swing.JSlider();
        SliderLabel = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        randomOrderCheckBox = new javax.swing.JCheckBox();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel3 = new javax.swing.JLabel();
        loadBulkButton = new javax.swing.JButton();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel4 = new javax.swing.JLabel();
        loadVideoButton = new javax.swing.JButton();
        jSeparator5 = new javax.swing.JSeparator();
        jSeparator6 = new javax.swing.JSeparator();

        jLabel1.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jLabel1.setText("Active filters");

        filtersPanel.setToolTipText("");

        imageCountTitle.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        imageCountTitle.setText("Image Count");

        imageCountValue.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        imageCountValue.setText("CountValue");

        filterList.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "blur", "saturation", "contrast ", "some other filter" }));
        filterList.addActionListener(this::filterListActionPerformed);

        addFilterButton.setText("add");
        addFilterButton.setPreferredSize(new java.awt.Dimension(82, 22));
        addFilterButton.addActionListener(this::addFilterButtonActionPerformed);

        SliderLabel.setFont(new java.awt.Font("Liberation Sans", 0, 10)); // NOI18N
        SliderLabel.setLabelFor(filterIntecitySlider);
        SliderLabel.setText("999%");
        SliderLabel.setToolTipText("");
        SliderLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        SliderLabel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        randomOrderCheckBox.setText("random order");
        randomOrderCheckBox.addActionListener(this::randomOrderCheckBoxActionPerformed);

        jLabel3.setText("load bulk");

        loadBulkButton.setText("load");
        loadBulkButton.addActionListener(this::loadBulkButtonActionPerformed);

        jLabel4.setText("load video");

        loadVideoButton.setText("load");
        loadVideoButton.addActionListener(this::loadVideoButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator5)
            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 1, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(randomOrderCheckBox)))
            .addComponent(jSeparator6)
            .addComponent(jSeparator4, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(imageCountTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(imageCountValue, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(filtersPanel)
                            .addComponent(filterList, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(filterIntecitySlider, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(SliderLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(addFilterButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(loadBulkButton))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(loadVideoButton)))
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(imageCountTitle)
                    .addComponent(imageCountValue))
                .addGap(2, 2, 2)
                .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(filtersPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(filterList, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(filterIntecitySlider, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(SliderLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(addFilterButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(randomOrderCheckBox)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(jSeparator6, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(loadBulkButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(loadVideoButton))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void filterListActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_filterListActionPerformed
        // TODO add your handling code here:
        this.selectedFilter = availableFilters.get(this.filterList.getSelectedIndex());
    }//GEN-LAST:event_filterListActionPerformed

    private void addFilterButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addFilterButtonActionPerformed
        // TODO add your handling code here:
        addFilterAction.run();
    }//GEN-LAST:event_addFilterButtonActionPerformed

    private void randomOrderCheckBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_randomOrderCheckBoxActionPerformed
        // TODO add your handling code here:
        toggleRandomAction.accept(randomOrderCheckBox.isSelected());
    }//GEN-LAST:event_randomOrderCheckBoxActionPerformed

    private void loadBulkButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loadBulkButtonActionPerformed
        // TODO add your handling code here:
        loadBulkAction.run();
    }//GEN-LAST:event_loadBulkButtonActionPerformed

    private void loadVideoButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loadVideoButtonActionPerformed
        // TODO add your handling code here:
        loadVideoAction.run();
    }//GEN-LAST:event_loadVideoButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel SliderLabel;
    private javax.swing.JButton addFilterButton;
    private javax.swing.JSlider filterIntecitySlider;
    private javax.swing.JComboBox<String> filterList;
    private javax.swing.JScrollPane filtersPanel;
    private javax.swing.JLabel imageCountTitle;
    private javax.swing.JLabel imageCountValue;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JButton loadBulkButton;
    private javax.swing.JButton loadVideoButton;
    private javax.swing.JCheckBox randomOrderCheckBox;
    // End of variables declaration//GEN-END:variables
}
