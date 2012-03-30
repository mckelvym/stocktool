/**
 * 
 */
package stocktool.events;

import java.util.EventObject;

/**
 * @author mark
 *
 */
public class CalculateSellEvent extends EventObject
{
	private static final long	serialVersionUID	= -4745980499034513731L;
	private final double		capitalWorth;
	private final double		numberOfShares;
	private final double		targetPricePerShare;
	private final double		tradingFee;

	public CalculateSellEvent(final Object p_Source, final double p_CapitalWorth,
			final double p_NumberOfShares, final double p_TargetPricePerShare,
			final double p_TradingFee)
	{
		super(p_Source);
		capitalWorth = p_CapitalWorth;
		numberOfShares = p_NumberOfShares;
		targetPricePerShare = p_TargetPricePerShare;
		tradingFee = p_TradingFee;
	}
	
	public CalculateSellEvent(final Object p_Source, final String p_CapitalWorth,
			final String p_NumberOfShares, final String p_TargetPricePerShare,
			final String p_TradingFee)
	{
		super(p_Source);
		capitalWorth = p_CapitalWorth.isEmpty()? 0.0 : Double.parseDouble(p_CapitalWorth);
		numberOfShares = p_NumberOfShares.isEmpty()? 0.0 :  Double.parseDouble(p_NumberOfShares);
		targetPricePerShare = p_TargetPricePerShare.isEmpty()? 0.0 : Double.parseDouble(p_TargetPricePerShare);
		tradingFee = p_TradingFee.isEmpty()? 0.0 : Double.parseDouble(p_TradingFee);
	}

	/**
	 * @return the capitalWorth
	 */
	public double getCapitalWorth()
	{
		return capitalWorth;
	}

	/**
	 * @return the numberOfShares
	 */
	public double getNumberOfShares()
	{
		return numberOfShares;
	}

	/**
	 * @return the targetPricePerShare
	 */
	public double getTargetPricePerShare()
	{
		return targetPricePerShare;
	}

	/**
	 * @return the tradingFee
	 */
	public double getTradingFee()
	{
		return tradingFee;
	}
}
