#!/usr/bin/perl

use strict;
use warnings;

# Configuration
my $mongo_host = "localhost";      # MongoDB Host
my $mongo_port = "27017";          # MongoDB Port
my $mongo_db   = "bjft_finance_db";              # The database to restore
my $dump_path  = "D:\\Temp\\db\\dump";

# Function to restore a collection
sub restore_collection {
    my ($collection) = @_;

    my $cmd = "D:\\mogo-dev-tools\\bin\\mongorestore --host $mongo_host --port $mongo_port --db $mongo_db --collection $collection $dump_path/$mongo_db/$collection.bson";

    print "Restoring collection: $collection\n";
    system($cmd) == 0 or die "Failed to restore collection $collection: $!";
    print "Restoration complete for collection: $collection\n";
}

# Main script execution
opendir(DIR, "$dump_path/$mongo_db") or die "Cannot open directory: $dump_path/$mongo_db";
my @collections = grep { /\.bson$/ } readdir(DIR);
closedir(DIR);

# Removing .bson extension to get collection names
@collections = map { s/\.bson$//r } @collections;

# Restore each collection
foreach my $collection (@collections) {
    restore_collection($collection);
}

print "All collections restored successfully!\n";