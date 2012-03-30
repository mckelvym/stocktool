package stocktool.managers;

import org.eclipse.ui.IViewPart;
import org.eclipse.ui.IWorkbenchPage;
import org.eclipse.ui.PartInitException;

import stocktool.Activator;
import stocktool.controllers.MainController;
import stocktool.models.DefaultModel;
import stocktool.models.interfaces.IDefaultModel;
import stocktool.views.MainView;
import stocktool.views.interfaces.IMainViewInterface;

public class ManagerSingleton
{
	/**
	 * GlobeSectionManagerHolder is loaded on the first execution of
	 * GlobeSectionManager.getInstance() or the first access to
	 * GlobeSectionManagerHolder.INSTANCE, not before.
	 */
	private static class ManagerHolder
	{
		private static final ManagerSingleton	INSTANCE	= new ManagerSingleton();
	}

	public static ManagerSingleton getInstance()
	{
		return ManagerHolder.INSTANCE;
	}

	private IWorkbenchPage	m_WbPage;

	private ManagerSingleton()
	{
		m_WbPage = null;

	}

	public void setupSection()
	{
		if (m_WbPage == null)
		{
			m_WbPage = Activator.getDefault().getWorkbench()
					.getActiveWorkbenchWindow().getActivePage();
		}

		try
		{
			// RCP Views
			final IViewPart mainViewPart = m_WbPage.showView(MainView.ID, "0",
					IWorkbenchPage.VIEW_ACTIVATE);

			// Views
			final IMainViewInterface mainView = (IMainViewInterface) mainViewPart;

			// Models
			final IDefaultModel defaultModel = new DefaultModel();

			new MainController(mainView, defaultModel);
		}
		catch (final PartInitException e)
		{
			e.printStackTrace();
		}
	}
}
