public class UserToMemberAdapter {

    public static Member toMember(User user, boolean hasTrainer) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }

        return new Member(
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getUsername(),
                user.getPassword(),
                hasTrainer
        );
    }
}
