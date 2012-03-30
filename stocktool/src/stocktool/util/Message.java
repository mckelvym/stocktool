package stocktool.util;

import org.apache.log4j.Logger;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.IStatus;
import org.eclipse.core.runtime.Status;
import org.eclipse.jface.action.IStatusLineManager;
import org.eclipse.swt.widgets.Display;
import org.eclipse.ui.progress.UIJob;

import stocktool.ApplicationWorkbenchWindowAdvisor;

/**
 * @author mckelvym
 * 
 */
public class Message
{
	public enum MessageType
	{
		ERROR, INFO
	}

	static Logger	log	= Logger.getLogger(Message.class.toString());	;

	public static void set(final MessageType p_Type, final String p_Message,
			final Boolean p_ShowDialog)
	{
		new UIJob("Awaiting user response")
		{
			@Override
			public IStatus runInUIThread(final IProgressMonitor p_Monitor)
			{
				DialogFactory dialogFactory;
				final IStatusLineManager manager = ApplicationWorkbenchWindowAdvisor.configurer
						.getActionBarConfigurer().getStatusLineManager();
				switch (p_Type)
				{
					case INFO:
						manager.setMessage(p_Message);
						if (p_ShowDialog)
						{
							dialogFactory = new DialogFactory(Display
									.getDefault().getActiveShell(),
									"Information");
							dialogFactory.outputMessage(p_Message);
						}
						break;
					case ERROR:
						manager.setMessage(p_Message);
						if (p_ShowDialog)
						{
							dialogFactory = new DialogFactory(Display
									.getDefault().getActiveShell(), "Error");
							dialogFactory.outputError(p_Message);
						}
						break;
				}
				return Status.OK_STATUS;
			}
		}.schedule();
	}

	public static void setError(final String p_Message)
	{
		Message.set(MessageType.ERROR, p_Message, true);
	}

	public static void setInfo(final String p_Message)
	{
		Message.set(MessageType.INFO, p_Message, true);
	}

	public static void setError(final String p_Message, Boolean p_ShowDialog)
	{
		Message.set(MessageType.ERROR, p_Message, p_ShowDialog);
	}

	public static void setInfo(final String p_Message, Boolean p_ShowDialog)
	{
		Message.set(MessageType.INFO, p_Message, p_ShowDialog);
	}
}
