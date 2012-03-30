package stocktool.listeners;

import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.events.SelectionListener;

/**
 * Implements the SelectionListener class to provide only one method for the 
 * user to override. The default selected method just passes along to the widget selected method. * 
 */
public abstract class DefaultedSelectionListener implements SelectionListener 
{
	public void widgetDefaultSelected(SelectionEvent e) 
	{
		widgetSelected(e);
	}

	public abstract void widgetSelected(SelectionEvent e);
}