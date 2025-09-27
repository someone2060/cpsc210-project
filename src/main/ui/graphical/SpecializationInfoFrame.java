package ui.graphical;

import javax.swing.JFrame;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;

import model.Course;
import model.CourseRequirement;
import model.CourseRequirement.Connective;
import model.Specialization;

public class SpecializationInfoFrame extends JFrame {
    private JTree tree;

    public SpecializationInfoFrame(Specialization specialization) {
        super(specialization.getName() + " specialization details");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        DefaultMutableTreeNode dmtn = new DefaultMutableTreeNode(specialization.getName());
        dmtn.add(addCourseRequirement(dmtn, specialization));
        tree = new JTree(dmtn);

        add(tree);
    }

    private DefaultMutableTreeNode addCourseRequirement(DefaultMutableTreeNode tree, 
            CourseRequirement courseRequirement) {
        DefaultMutableTreeNode out = new DefaultMutableTreeNode(
                (courseRequirement.getConnective() == Connective.AND) ? "All of:" : "One of:");
        for (Course c : courseRequirement.getCourses()) {
            tree.add(new DefaultMutableTreeNode(c.display()));
        }
        for (CourseRequirement cr : courseRequirement.getCourseRequirements()) {
            tree.add(addCourseRequirement(tree, cr));
        }
        return out;
    }
}
