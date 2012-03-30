package stocktool.listeners;

import org.eclipse.swt.events.VerifyEvent;
import org.eclipse.swt.events.VerifyListener;
import org.eclipse.swt.widgets.Text;

/**
 * This class can be added as a Verify listener to a text box to limit
 * the input to valid numbers. When the Verify event is triggerred, this object's
 * handleEvent method is called for verification and validation.
 */
public class NumberVerifyListener implements VerifyListener
{
	@Override
	public void verifyText(VerifyEvent event)
	{	
		final Text textBox = (Text) event.widget;
		String tempString = event.text;
		char[] chars = new char[tempString.length()];
		tempString.getChars(0, chars.length, chars, 0);
		
		for (int i = 0; i < chars.length; i++) 
		{
			if (!('0' <= chars[i] && chars[i] <= '9'))
			{
				if (chars[i] != '.' && chars[i] != '-')
				{
					event.doit = false;
					return;
				}
				if ('.' == chars[i])
				{
					if (textBox.getText().indexOf('.') != -1)
					{
						event.doit = false;
						return;
					}
				}
				if ('-' == chars[i])
				{
					if ((textBox.getCaretPosition() != 0)
						|| (i != 0))
					{
						event.doit = false;
						return;
					}  
				}
			}
		}
	}
}