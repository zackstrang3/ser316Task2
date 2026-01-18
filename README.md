#############################################
README
Zackery Strange
#############################################
===============================================
              Branch Structure
===============================================
------------------------------------------------
------Branches----------
dev
documentation
feature1
feature2
feature3
hotfix
------------------------
main
-Initial Number guessing game
-current working version
-----------------------
feature1 
-experimental branch for specific user story
-Allows user to quit game using negative number
-----------------------
feature2 
-experimental branch for specific user story
-Gives user a maximum number of attempts
-----------------------
feature3
-experimental branch for specific user story
-Adds hints for user
-----------------------
hotfix
-branch for quick minor fixes that aren't specific
-fixed randomInt to include max value
----------------------
dev
-branch for merging all updated features
-updates main branches current working version
================================================
        LEARNING SUMMARY
================================================
Logs -        Part of git that allows you go see commits and branches which gives you a visual of the history
              and logical intent.
Merge -       combines two branches and creates merge commit unless fast-forward. Keeps branch
              history visible.

Rebase -      Rewrites commits by putting them on top of another branch which produces linear history. Doesn't 
              keep history entack 
Squash -      Can overwrite multiple comments into one. Keeps history cleaner and easier to read. If there are a ton of commits       and a merge on another branch can make it look better for readability, less noisy/distracting.
              

cherry-pick - For a single commit onto another branch, best applied for urgent hotfixes to main without bringing in other
              work. Great for minimal fixes and quick.
================================================             
            Observations
================================================
---------------------------
feature1 - merged from dev -> feature1 first(conflict resolved early), then merged into dev. Logs show merge commits.
feature2 - rebased onto dev to keep history more linear, after feature3 was merged into dev, feature2 was revisited and    
           updated again to incorporate the latests changes before being merged back into dev fixing the conflicts. Some 
           changes were made for incorporating all features and making sure logic was intact, then reverse merged to ensure
           linear fit and that all versions were current.
feature3-  squashed multiple messy commits into a single meaningful commit then integraded into dev.

---------What I learned-------------------------
From the observations and going back, one thing that was great was how nice cherry-pick felt after fixing all the 
conflicts. But when merging and doing conflict resolution there were times like in the instance of revisiting feature2
I did miss some logic that I had to incorporated back into dev branch that I had missed from adding the other features
while doing conflict resolution that passed testing. This was caught during the merge and clean up which could have
been overlooked otherwise which solidifies the necesity of the branches and how useful git is. All of this can be applied
to future projects but rebase still seems like it deletes some past history that might be useful in the future of developemntal phase which I might have a different perspective on it later.

