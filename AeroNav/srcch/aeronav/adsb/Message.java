package ch.epfl.javions.adsb;


import ch.epfl.javions.aircraft.IcaoAddress;



public interface Message {
    /**
     *

     *  @return the timestamp of this message in nanoseconds.
     *
     */
    public abstract long timeStampNs();

    /**
     *
     *@return the ICAO address associated with this message.
     *
     */
    public abstract IcaoAddress icaoAddress();
}
