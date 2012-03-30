package stocktool.util;

import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.swt.SWT;
import org.eclipse.swt.widgets.FileDialog;
import org.eclipse.swt.widgets.MessageBox;
import org.eclipse.swt.widgets.Shell;

public final class DialogFactory 
{
	/**
	 * The shell that dialogs should have as a "parent".
	 */
	private Shell shell;
	/**
	 * The default title for dialog windows.
	 */
	private final String viewTitle;
	
	/**
	 * Create a new dialog factory to which dialogs will be attached to the specified shell.
	 * @param shell Dialogs will be "children" of this shell.
	 */
	public DialogFactory(Shell shell, String appTitle){
		this.shell = shell;
		this.viewTitle = appTitle;
	}
	
	/**
	 * Show a FileDialog to the user that has filter extensions and names set, return the result.
	 * @param requestType SWT.OPEN or SWT.SAVE
	 * @param extensions The list of allowed extensions.
	 * @param filterNames The list of descriptions for the allowed extensions.
	 * @return The filename that the user has chosen.
	 */
	public String askForFile(int requestType, String[] extensions, String[] filterNames)
	{
		final FileDialog dialog = new FileDialog(shell, requestType);
		
		dialog.setFilterExtensions(extensions);
		dialog.setFilterNames(filterNames);
		return dialog.open();
	}
	
	/**
	 * Show a FileDialog to the user that has filter extensions and names set, as well as the path and
	 * a predefined filename set, return the result.
	 * @param requestType SWT.OPEN or SWT.SAVE
	 * @param extensions The list of allowed extensions.
	 * @param filterNames The list of descriptions for the allowed extensions.
	 * @param path The path to open up to initially.
	 * @param name The initial filename to use.
	 * @return The filename that the user has chosen.
	 */
	public String askForDest(int requestType, String[] extensions, String[] filterNames, 
			String path, String name)
	{
		final FileDialog dialog = new FileDialog(shell, requestType);

		dialog.setFilterExtensions(extensions);
		dialog.setFilterNames(filterNames);
		dialog.setFilterPath(path);
		dialog.setFileName(name);
		return dialog.open();
	}

	/**
	 * Open an information dialog to the user displaying the given message.
	 * @param messageString The message to show to the user.
	 */
	public void outputMessage(final String messageString )
	{
		MessageDialog.openInformation(shell, viewTitle, messageString);
	}
	

	/**
	 * Open an information dialog to the user displaying the given message and a customized title.
	 * @param titleString The title to display instead of the standard one.
	 * @param messageString The message to show to the user.
	 */
	public void outputMessage ( final String titleString, final String messageString)
	{
		MessageDialog.openInformation(shell, titleString, messageString);
	}

	/**
	 * Open an error dialog to the user displaying the given message.
	 * @param errorString The message to show to the user.
	 */
	public void outputError(final String errorString)
	{
		MessageDialog.openError(shell, viewTitle, errorString);
	}
	
	/**
	 * Open a YES/NO Question dialog to the user displaying the given message and customized title.
	 * @param titleString The title to display instead of the standard one.
	 * @param messageString The message to show to the user.
	 * @return True if user clicked yes, false if they did not click yes.
	 */
	public Boolean askYesNo(final String titleString, final String messageString)
	{
		MessageBox messageBox = new MessageBox(shell, SWT.ICON_QUESTION | SWT.YES | SWT.NO);
		messageBox.setMessage(messageString);
		messageBox.setText(titleString);
		int response = messageBox.open();
		if (response == SWT.YES)
			return true;
		else
			return false;
	}
}