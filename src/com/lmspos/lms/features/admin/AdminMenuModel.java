package com.lmspos.lms.features.admin;

import com.lmspos.lms.repository.dto.Category;
import com.lmspos.lms.services.CourseService;
import com.lmspos.lms.services.ReportService;

public class AdminMenuModel {
    private final CourseService courseService = new CourseService();
    private final ReportService reportService = new ReportService();

    public String report() { return reportService.adminReport(); }
    public void showCategories() { courseService.printCategories(); }
    public Category findCategory(int id) { return courseService.findCategory(id); }
    public String addCategory(String name) { return courseService.addCategory(name); }
    public String deleteCategory(Category category) { return courseService.deleteCategory(category); }

    public String renameCategory(Category category, String name) {
        category.name = name;
        return "Category renamed.";
    }
}
