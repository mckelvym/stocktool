package stocktool;

import org.eclipse.swt.SWT;
import org.eclipse.swt.graphics.Point;
import org.eclipse.ui.application.ActionBarAdvisor;
import org.eclipse.ui.application.IActionBarConfigurer;
import org.eclipse.ui.application.IWorkbenchWindowConfigurer;
import org.eclipse.ui.application.WorkbenchWindowAdvisor;

public class ApplicationWorkbenchWindowAdvisor extends WorkbenchWindowAdvisor 
{
	public static IWorkbenchWindowConfigurer configurer;
	
	public ApplicationWorkbenchWindowAdvisor(IWorkbenchWindowConfigurer configurer)
	{
		super(configurer);
	}

	public ActionBarAdvisor createActionBarAdvisor(
			IActionBarConfigurer configurer) 
	{
		return new ApplicationActionBarAdvisor(configurer);
	}

	public void preWindowOpen()
	{
		IWorkbenchWindowConfigurer configurer = getWindowConfigurer();
		ApplicationWorkbenchWindowAdvisor.configurer = configurer;
		configurer.setInitialSize(new Point(300, 350));
		configurer.setShowCoolBar(false);
		configurer.setShowStatusLine(false);
		configurer.setTitle("Stocktool");
	}
	
	public void postWindowOpen()
	{	
//		IWorkbenchWindowConfigurer configurer = getWindowConfigurer();
//		configurer.getWindow().getShell().setSize(configurer.getWindow().getShell().computeSize(SWT.DEFAULT, SWT.DEFAULT));
	}
}
