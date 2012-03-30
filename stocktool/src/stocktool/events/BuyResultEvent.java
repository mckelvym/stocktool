package stocktool.events;

import java.text.DecimalFormat;
import java.util.EventObject;

public class BuyResultEvent extends EventObject
{
	/**
	 * 
	 */
	private static final long	serialVersionUID	= 6531097353410673605L;
	private final double		capitalDifference;
	private final double		numberOfShares;
	private final double		percentChange;
	private final DecimalFormat formatter;

	public BuyResultEvent(final Object p_Source, final double p_NumberOfShares,
			final double p_CapitalDifference, final double p_PercentChange)
	{
		super(p_Source);
		numberOfShares = p_NumberOfShares;
		capitalDifference = p_CapitalDifference;
		percentChange = p_PercentChange;
		formatter  = new DecimalFormat("#.##");
	}

	/**
	 * @return the capitalDifference
	 */
	public double getCapitalDifference()
	{
		return capitalDifference;
	}
	
	/**
	 * @return the capitalDifference
	 */
	public String getCapitalDifferenceString()
	{
		return formatter.format(capitalDifference);
	}

	/**
	 * @return the numberOfShares
	 */
	public double getNumberOfShares()
	{
		return numberOfShares;
	}
	
	/**
	 * @return the numberOfShares
	 */
	public String getNumberOfSharesString()
	{
		return formatter.format(numberOfShares);
	}

	/**
	 * @return the percentChange
	 */
	public double getPercentChange()
	{
		return percentChange;
	}
	
	/**
	 * @return the percentChange
	 */
	public String getPercentChangeString()
	{
		return formatter.format(percentChange);
	}
}
