package uz.pdp.group.exceptions;

public class GroupsFullException extends RuntimeException {
    public GroupsFullException(String message) {
        super(message);
    }
}
