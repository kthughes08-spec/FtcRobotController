
// This acts as a method of updating FollowerConstants without direct access to it.
public FConstants { // This is how we change Follower Constants.
    static {
        // Select our localizer
        FollowerConstants.localizers = Localizers.OTOS;

        // We can change the value of any variable/constant of FollowerConstants.
        FollowerConstants.mass = 10; // In kg
    }
}